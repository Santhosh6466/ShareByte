package com.Project.ShareByte.controllers;

import com.Project.ShareByte.models.User;
import com.Project.ShareByte.services.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/user")
public class UserProfileController {
    @Autowired
    UserProfileService userProfileService;

    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(@RequestHeader("Authorization") String header) {
        String token = header.substring(7);
        User user = userProfileService.getLoggedInUser(token);

        Map<String, Object> profile = new HashMap<>();

        profile.put("username", user.getUsername());
        profile.put("deliveredCount", user.getDeliveredCount());
        profile.put("takenCount", user.getTakenCount());
        profile.put("createdAt", user.getCreatedAt());
        return ResponseEntity.ok(profile);
    }
}
