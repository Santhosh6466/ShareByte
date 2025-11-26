package com.Project.ShareByte.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class RequestFood {
    @Id
    private String id;
    private String foodId;
    private String requestedBy; // Username of person requesting
    private String ownerName;   // Owner of the food (who uploaded it)
    private boolean accepted = false;  // To approve later
    private boolean delivered = false; // When completed
}
