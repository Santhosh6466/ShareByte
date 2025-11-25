package com.Project.ShareByte.controllers;

import com.Project.ShareByte.configs.JwtUtil;
import com.Project.ShareByte.models.User;
import com.Project.ShareByte.services.UserService;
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
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;   //  Needed for login

    @Autowired
    private JwtUtil jwtUtil;    //  Token generator

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User createdUser = userService.register(user);
            return ResponseEntity.ok(createdUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginUser) {

        // 1️⃣ Authenticate using Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUser.getUsername(),
                        loginUser.getPassword()
                )
        );

        // 2️⃣ Get UserDetails from authentication
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 3️⃣ Generate JWT Token
        String jwt = jwtUtil.generateToken(userDetails);

        // 4️⃣ Return token in response
        return ResponseEntity.ok(jwt);
    }
}
