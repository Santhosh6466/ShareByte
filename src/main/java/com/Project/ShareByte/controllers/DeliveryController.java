package com.Project.ShareByte.controllers;

import com.Project.ShareByte.DTOS.DeliveryResponseDTO;
import com.Project.ShareByte.services.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    // ---------------- CREATE DELIVERY ----------------
    @PostMapping("/create")
    public ResponseEntity<DeliveryResponseDTO> createDelivery(
            @RequestParam String foodRequestId,
            @RequestParam String deliveredTo) {

        String deliveredBy = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                deliveryService.createDelivery(
                        foodRequestId,
                        deliveredTo,
                        deliveredBy
                )
        );
    }

    // ---------------- APPROVE DELIVERY ----------------
    @PostMapping("/{deliveryId}/approve")
    public ResponseEntity<DeliveryResponseDTO> approveDelivery(
            @PathVariable String deliveryId) {

        String currentUser = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                deliveryService.approveDelivery(deliveryId, currentUser)
        );
    }

    // ---------------- VERIFY OTP ----------------
    @PostMapping("/{deliveryId}/verify-otp")
    public ResponseEntity<DeliveryResponseDTO> verifyOtp(
            @PathVariable String deliveryId,
            @RequestBody Map<String, String> body) {

        String currentUser = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        String otp = body.get("otp");

        return ResponseEntity.ok(
                deliveryService.verifyPickupOtp(deliveryId, otp, currentUser)
        );
    }

    // ---------------- GET ALL DELIVERIES ----------------
    @GetMapping("/all")
    public ResponseEntity<List<DeliveryResponseDTO>> getAllDeliveries() {
        return ResponseEntity.ok(
                deliveryService.getAllDeliveries()
        );
    }
}