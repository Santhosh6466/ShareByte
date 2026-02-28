package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.UserRepository;
import com.Project.ShareByte.enums.UserRole;
import com.Project.ShareByte.exceptions.BadRequestException;
import com.Project.ShareByte.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {

        if (userRepo.existsByUsername(user.getUsername())) {
            throw new BadRequestException("Username already exists!");
        }

        user.setRole(UserRole.ROLE_USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepo.save(user);
    }
}