package com.Project.ShareByte.controllers;

import com.Project.ShareByte.DTOS.LoginRequestDTO;
import com.Project.ShareByte.DTOS.LoginResponseDTO;
import com.Project.ShareByte.DTOS.RegisterInitiateDTO;
import com.Project.ShareByte.DTOS.VerifyOtpDTO;
import com.Project.ShareByte.configs.JwtUtil;
import com.Project.ShareByte.services.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    // ---------------- STEP 1: INITIATE REGISTRATION ----------------
    @PostMapping("/register/initiate")
    public ResponseEntity<?> initiateRegistration(
            @RequestBody RegisterInitiateDTO request) {

        registrationService.initiateRegistration(
                request.getUsername(),
                request.getPassword(),
                request.getEmail()
        );

        return ResponseEntity.ok("OTP sent successfully");
    }

    // ---------------- STEP 2: VERIFY OTP ----------------
    @PostMapping("/register/verify")
    public ResponseEntity<?> verifyOtp(
            @RequestBody VerifyOtpDTO request) {

        registrationService.verifyOtpAndCreateUser(
                request.getEmail(),
                request.getOtp()
        );

        return ResponseEntity.ok("User registered successfully");
    }

    // ---------------- LOGIN ----------------
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(
                new LoginResponseDTO(token, userDetails.getUsername())
        );
    }
}