package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.UserRepository;
import com.Project.ShareByte.configs.JwtUtil;
import com.Project.ShareByte.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserProfileService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;
    public User getLoggedInUser(String token) {
        String username = jwtUtil.extractUsername(token);
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
