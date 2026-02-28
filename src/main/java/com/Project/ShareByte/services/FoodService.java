package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.FoodRepository;
import com.Project.ShareByte.DTOS.FoodResponseDTO;
import com.Project.ShareByte.enums.FoodStatus;
import com.Project.ShareByte.exceptions.ResourceNotFoundException;
import com.Project.ShareByte.models.Food;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    // ---------------- ADD FOOD ----------------
    public Food addFood(Food food){
        food.setStatus(FoodStatus.AVAILABLE); // 🔥 Important
        return foodRepository.save(food);
    }

    // ---------------- GET ALL ----------------
    public List<FoodResponseDTO> getAllFood(){
        return foodRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ---------------- GET BY USER ----------------
    public List<FoodResponseDTO> getFoodByUser(String username){
        return foodRepository.findByUploadedBy(username)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ---------------- GET ENTITY ----------------
    public Food getFoodEntityById(String id) {
        return foodRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found"));
    }

    // ---------------- DELETE ----------------
    public void deleteFoodById(String id){
        if (!foodRepository.existsById(id)) {
            throw new ResourceNotFoundException("Food not found with id: " + id);
        }
        foodRepository.deleteById(id);
    }

    // ---------------- MAPPER ----------------
    private FoodResponseDTO mapToDTO(Food food) {
        FoodResponseDTO dto = new FoodResponseDTO();
        dto.setId(food.getId());
        dto.setFoodName(food.getFoodName());
        dto.setLocation(food.getLocation());
        dto.setUploadedBy(food.getUploadedBy());
        dto.setExpiryDate(food.getExpiryDate());
        dto.setPhotoUrl(food.getPhotoUrl());
        dto.setStatus(food.getStatus().name());
        return dto;
    }
}