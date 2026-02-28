package com.Project.ShareByte.services;

import com.Project.ShareByte.models.Food;

import java.util.List;

public interface FoodNearbyService {
    List<Food> findNearbyFood(double lat, double lng, double radiusKm);
}
