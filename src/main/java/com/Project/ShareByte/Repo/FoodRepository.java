package com.Project.ShareByte.Repo;

import com.Project.ShareByte.models.Food;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface FoodRepository extends MongoRepository<Food,String> {
    public List<Food> findByUploadedBy(String uploadedBy);
}
