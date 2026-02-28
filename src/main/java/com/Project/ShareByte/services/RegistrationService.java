package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.PendingUserRepository;
import com.Project.ShareByte.Repo.UserRepository;
import com.Project.ShareByte.enums.UserRole;
import com.Project.ShareByte.exceptions.BadRequestException;
import com.Project.ShareByte.models.PendingUser;
import com.Project.ShareByte.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class RegistrationService {

    private static final int OTP_EXPIRY_MINUTES = 5;

    @Autowired
    private PendingUserRepository pendingRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void initiateRegistration(String username, String password, String email) {

        if (userRepo.existsByUsername(username)) {
            throw new BadRequestException("Username already exists");
        }

        if (userRepo.findByEmail(email).isPresent()) {
            throw new BadRequestException("Email already registered");
        }

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        PendingUser pending = new PendingUser();
        pending.setUsername(username);
        pending.setPassword(passwordEncoder.encode(password));
        pending.setEmail(email);
        pending.setOtp(otp);
        pending.setExpiresAt(LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES));

        pendingRepo.save(pending);

        // Send Email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your ShareByte Verification Code");
        String body = "Hello,\n\n" +
                "To complete your verification for ShareByte, please use the following One-Time Password (OTP):\n\n" +
                "Verification Code: " + otp + "\n\n" +
                "This code is valid for 5 minutes. For your security, please do not share this code with anyone.\n\n" +
                "If you did not request this code, please ignore this email.\n\n" +
                "Best regards,\n" +
                "The ShareByte Team";

        message.setText(body);
        mailSender.send(message);
    }

    public void verifyOtpAndCreateUser(String email, String otp) {

        PendingUser pending = pendingRepo.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("No pending registration found"));

        if (pending.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("OTP expired");
        }

        if (!pending.getOtp().equals(otp)) {
            throw new BadRequestException("Invalid OTP");
        }

        // Create real user
        User user = new User();
        user.setUsername(pending.getUsername());
        user.setPassword(pending.getPassword());
        user.setEmail(pending.getEmail());
        user.setRole(UserRole.ROLE_USER);

        userRepo.save(user);

        // Delete pending record
        pendingRepo.delete(pending);
    }
}