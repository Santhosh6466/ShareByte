package com.Project.ShareByte.models;

import com.Project.ShareByte.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String username;
    private String password;
    private String email;
    @Field(targetType = FieldType.STRING)
    private UserRole role = UserRole.ROLE_USER;
    private int deliveredCount = 0;
    private int foodUploadCount = 0;
    private int takenCount = 0;
    private Double latitude;
    private Double longitude;
    private LocalDateTime createdAt = LocalDateTime.now();
}
