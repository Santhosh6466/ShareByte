package com.Project.ShareByte.models;

import com.Project.ShareByte.enums.DeliveryStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@NoArgsConstructor
@Data
@Document(collection = "Deliveries")
public class Delivery {

    @Id
    private String deliveryId;

    private String foodRequestId;
    private String deliveredTo;
    private String deliveredBy;
    private Double latitude;
    private Double longitude;
    private String pickupOtp;
    private LocalDateTime otpGeneratedAt;
    private DeliveryStatus status = DeliveryStatus.REQUESTED;


    // renamed for clarity
    private LocalDateTime deliveredAt;

    private boolean delivered = false;
}
