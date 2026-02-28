package com.Project.ShareByte.controllers;

import com.Project.ShareByte.DTOS.FoodRequestResponseDTO;
import com.Project.ShareByte.services.FoodRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food/request")
public class FoodRequestController {

    @Autowired
    private FoodRequestService requestService;

    // ---------------- CREATE REQUEST ----------------
    @PostMapping("/{foodId}")
    public ResponseEntity<FoodRequestResponseDTO> requestFood(
            @PathVariable String foodId) {

        String requester = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                requestService.createRequest(foodId, requester)
        );
    }

    // ---------------- GET MY REQUESTS ----------------
    @GetMapping("/my")
    public ResponseEntity<List<FoodRequestResponseDTO>> getMyRequests() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                requestService.getMyRequests(username)
        );
    }

    // -------- GET REQUESTS ON MY UPLOADED FOOD --------
    @GetMapping("/received")
    public ResponseEntity<List<FoodRequestResponseDTO>> getRequestsOnMyFood() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                requestService.getRequestsOnMyFood(username)
        );
    }

    // ---------------- ACCEPT REQUEST ----------------
    @PutMapping("/{id}/accept")
    public ResponseEntity<FoodRequestResponseDTO> acceptRequest(
            @PathVariable String id) {

        String currentUser = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                requestService.acceptRequest(id, currentUser)
        );
    }

    // ---------------- REJECT REQUEST ----------------
    @DeleteMapping("/{id}/reject")
    public ResponseEntity<FoodRequestResponseDTO> rejectRequest(
            @PathVariable String id) {

        String currentUser = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                requestService.rejectRequest(id, currentUser)
        );
    }

    // ---------------- CANCEL REQUEST ----------------
    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<String> cancelRequest(@PathVariable String id) {

        String requester = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        requestService.cancelRequest(id, requester);

        return ResponseEntity.ok("Request cancelled successfully");
    }
}