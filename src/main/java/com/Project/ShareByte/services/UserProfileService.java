package com.Project.ShareByte.services;

import com.Project.ShareByte.DTOS.UserProfileDTO;
import com.Project.ShareByte.Repo.UserRepository;
import com.Project.ShareByte.exceptions.ResourceNotFoundException;
import com.Project.ShareByte.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService {

    @Autowired
    private UserRepository userRepository;

    public UserProfileDTO getProfile(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return new UserProfileDTO(
                user.getUsername(),
                user.getDeliveredCount(),
                user.getTakenCount(),
                user.getCreatedAt()
        );
    }
}