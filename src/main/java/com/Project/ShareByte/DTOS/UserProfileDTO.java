package com.Project.ShareByte.DTOS;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UserProfileDTO {
    private String username;
    private int deliveredCount;
    private int takenCount;
    private LocalDateTime createdAt;
}
