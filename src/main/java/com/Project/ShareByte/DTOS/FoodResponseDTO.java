package com.Project.ShareByte.DTOS;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FoodResponseDTO {
    private String id;
    private String foodName;
    private String location;
    private String uploadedBy;
    private LocalDate expiryDate;
    private String photoUrl;
    private String status;
}