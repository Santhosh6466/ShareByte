package com.Project.ShareByte.services;

import com.Project.ShareByte.DTOS.DeliveryResponseDTO;
import com.Project.ShareByte.Repo.*;
import com.Project.ShareByte.enums.*;
import com.Project.ShareByte.exceptions.*;
import com.Project.ShareByte.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class DeliveryService {

    private static final int OTP_EXPIRY_MINUTES = 10;

    @Autowired private DeliveryRepository deliveryRepository;
    @Autowired private FoodRequestRepository foodRequestRepository;
    @Autowired private FoodRepository foodRepository;
    @Autowired private UserRepository userRepository;

    public DeliveryResponseDTO createDelivery(
            String foodRequestId,
            String deliveredTo,
            String deliveredBy) {

        FoodRequest request = foodRequestRepository.findById(foodRequestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food request not found"));

        if (request.getStatus() != FoodRequestStatus.ACCEPTED) {
            throw new BadRequestException("Food request is not accepted");
        }

        Delivery delivery = new Delivery();
        delivery.setFoodRequestId(foodRequestId);
        delivery.setDeliveredTo(deliveredTo);
        delivery.setDeliveredBy(deliveredBy);
        delivery.setStatus(DeliveryStatus.REQUESTED);

        return mapToDTO(deliveryRepository.save(delivery));
    }

    public DeliveryResponseDTO approveDelivery(String deliveryId, String currentUser) {

        Delivery delivery = getDelivery(deliveryId);

        if (!delivery.getDeliveredBy().equals(currentUser)) {
            throw new UnauthorizedException("Only donor can approve delivery");
        }

        if (delivery.getStatus() != DeliveryStatus.REQUESTED) {
            throw new BadRequestException("Delivery cannot be approved");
        }

        delivery.setStatus(DeliveryStatus.APPROVED);
        delivery.setPickupOtp(generateOtp());
        delivery.setOtpGeneratedAt(LocalDateTime.now());

        return mapToDTO(deliveryRepository.save(delivery));
    }

    public DeliveryResponseDTO verifyPickupOtp(
            String deliveryId,
            String otp,
            String currentUser) {

        Delivery delivery = getDelivery(deliveryId);

        if (!delivery.getDeliveredTo().equals(currentUser)) {
            throw new UnauthorizedException("Only receiver can verify OTP");
        }

        if (delivery.getStatus() != DeliveryStatus.APPROVED) {
            throw new BadRequestException("Delivery not approved yet");
        }

        if (delivery.getOtpGeneratedAt() == null ||
                delivery.getOtpGeneratedAt()
                        .plusMinutes(OTP_EXPIRY_MINUTES)
                        .isBefore(LocalDateTime.now())) {
            throw new BadRequestException("OTP expired");
        }

        if (!delivery.getPickupOtp().equals(otp)) {
            throw new BadRequestException("Invalid OTP");
        }

        delivery.setStatus(DeliveryStatus.PICKED_UP);
        delivery.setDeliveredAt(LocalDateTime.now());
        delivery.setPickupOtp(null);
        delivery.setOtpGeneratedAt(null);

        deliveryRepository.save(delivery);

        FoodRequest request = foodRequestRepository.findById(delivery.getFoodRequestId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food request not found"));

        request.setStatus(FoodRequestStatus.DELIVERED);
        foodRequestRepository.save(request);

        Food food = foodRepository.findById(request.getFoodId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found"));

        food.setStatus(FoodStatus.DELIVERED);
        foodRepository.save(food);

        userRepository.findByUsername(delivery.getDeliveredBy())
                .ifPresent(user -> {
                    user.setDeliveredCount(user.getDeliveredCount() + 1);
                    userRepository.save(user);
                });

        userRepository.findByUsername(delivery.getDeliveredTo())
                .ifPresent(user -> {
                    user.setTakenCount(user.getTakenCount() + 1);
                    userRepository.save(user);
                });

        return mapToDTO(delivery);
    }

    public List<DeliveryResponseDTO> getAllDeliveries() {
        return deliveryRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private Delivery getDelivery(String deliveryId) {
        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery not found"));
    }

    private String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    private DeliveryResponseDTO mapToDTO(Delivery delivery) {
        DeliveryResponseDTO dto = new DeliveryResponseDTO();
        dto.setDeliveryId(delivery.getDeliveryId());
        dto.setFoodRequestId(delivery.getFoodRequestId());
        dto.setDeliveredTo(delivery.getDeliveredTo());
        dto.setDeliveredBy(delivery.getDeliveredBy());
        dto.setDeliveredAt(delivery.getDeliveredAt());
        dto.setStatus(delivery.getStatus().name());
        return dto;
    }
}