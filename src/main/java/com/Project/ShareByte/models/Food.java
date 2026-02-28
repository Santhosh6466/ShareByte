package com.Project.ShareByte.models;
import com.Project.ShareByte.enums.FoodStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "foods")
public class Food {
    @Id
    private String id;
    private String foodName;
    private String location;
    private String phoneNumber;
    private String uploadedBy;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate expiryDate;
    private String photoUrl;
    private FoodStatus status = FoodStatus.AVAILABLE;
    private Double latitude;
    private Double longitude;

}
