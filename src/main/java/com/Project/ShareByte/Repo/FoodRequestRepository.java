package com.Project.ShareByte.Repo;

import com.Project.ShareByte.models.FoodRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface FoodRequestRepository extends MongoRepository<FoodRequest, String> {
    List<FoodRequest> findByRequestedBy(String username);

    List<FoodRequest> findByUploadedBy(String uploadedBy);

    boolean existsByFoodIdAndRequestedBy(String foodId, String requestedBy);



    List<FoodRequest> findByFoodId(String foodId);
}
