package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.FoodRepository;
import com.Project.ShareByte.enums.FoodStatus;
import com.Project.ShareByte.models.Food;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FoodNearbyServiceImpl implements FoodNearbyService {

    private final FoodRepository foodRepository;

    public FoodNearbyServiceImpl(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public List<Food> findNearbyFood(double lat, double lng, double radiusKm) {

        List<Food> allFood = foodRepository.findAll();

        return allFood.stream()

                // Only AVAILABLE food
                .filter(f -> f.getStatus() == FoodStatus.AVAILABLE)

                // Not expired
                .filter(f -> f.getExpiryDate() == null ||
                        !f.getExpiryDate().isBefore(LocalDate.now()))

                // Must have location
                .filter(f -> f.getLatitude() != null && f.getLongitude() != null)

                // Within radius
                .filter(f -> calculateDistance(
                        lat, lng,
                        f.getLatitude(),
                        f.getLongitude()
                ) <= radiusKm)

                .toList();
    }

    private double calculateDistance(
            double lat1, double lon1,
            double lat2, double lon2
    ) {
        final int EARTH_RADIUS = 6371; // KM

        double latDist = Math.toRadians(lat2 - lat1);
        double lonDist = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDist / 2) * Math.sin(latDist / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDist / 2) * Math.sin(lonDist / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }
}