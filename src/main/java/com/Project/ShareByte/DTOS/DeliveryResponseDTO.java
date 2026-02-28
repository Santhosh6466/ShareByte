package com.Project.ShareByte.DTOS;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeliveryResponseDTO {
    private String deliveryId;
    private String foodRequestId;
    private String deliveredTo;
    private String deliveredBy;
    private LocalDateTime deliveredAt;
    private String status;
}
