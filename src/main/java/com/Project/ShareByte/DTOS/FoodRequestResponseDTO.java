package com.Project.ShareByte.DTOS;
import lombok.Data;

@Data
public class FoodRequestResponseDTO {
    private String id;
    private String foodId;
    private String requestedBy;
    private String uploadedBy;
    private String status;
}
