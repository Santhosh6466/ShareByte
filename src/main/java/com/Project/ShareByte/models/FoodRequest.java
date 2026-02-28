package com.Project.ShareByte.models;

import com.Project.ShareByte.enums.FoodRequestStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "FoodRequests")
public class FoodRequest {
    @Id
    private String id;
    private String foodId;
    private String requestedBy; // Username of person requesting
    private String uploadedBy;   // Owner of the food (who uploaded it)
    private FoodRequestStatus status = FoodRequestStatus.PENDING;
}
