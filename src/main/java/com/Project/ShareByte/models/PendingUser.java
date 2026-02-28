package com.Project.ShareByte.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "pending_users")
public class PendingUser {

    @Id
    private String id;

    private String username;
    private String password;
    private String email;

    private String otp;
    private LocalDateTime expiresAt;
}