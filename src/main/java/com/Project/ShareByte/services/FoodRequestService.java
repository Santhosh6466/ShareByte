package com.Project.ShareByte.services;

import com.Project.ShareByte.Repo.*;
import com.Project.ShareByte.DTOS.FoodRequestResponseDTO;
import com.Project.ShareByte.enums.*;
import com.Project.ShareByte.exceptions.*;
import com.Project.ShareByte.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FoodRequestService {

    @Autowired private FoodRequestRepository requestRepo;
    @Autowired private FoodRepository foodRepository;

    // ---------------- CREATE REQUEST ----------------
    public FoodRequestResponseDTO createRequest(String foodId, String requester) {

        boolean exists = requestRepo.existsByFoodIdAndRequestedBy(foodId, requester);

        Food food = foodRepository.findById(foodId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found"));

        if (food.getUploadedBy().equals(requester))
            throw new BadRequestException("You cannot request your own food");

        if (food.getStatus() != FoodStatus.AVAILABLE)
            throw new BadRequestException("Food is no longer available");

        if (food.getExpiryDate() != null &&
                food.getExpiryDate().isBefore(LocalDate.now()))
            throw new BadRequestException("Food is expired");

        if (exists)
            throw new BadRequestException("You already requested this item");

        FoodRequest request = new FoodRequest();
        request.setFoodId(foodId);
        request.setRequestedBy(requester);
        request.setUploadedBy(food.getUploadedBy());
        request.setStatus(FoodRequestStatus.PENDING);

        return mapToDTO(requestRepo.save(request));
    }

    // ---------------- ACCEPT REQUEST ----------------
    public FoodRequestResponseDTO acceptRequest(String requestId, String currentUser) {

        FoodRequest request = requestRepo.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Request not found"));

        if (!request.getUploadedBy().equals(currentUser))
            throw new UnauthorizedException("You cannot accept this request");

        Food food = foodRepository.findById(request.getFoodId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found"));

        if (food.getStatus() != FoodStatus.AVAILABLE)
            throw new BadRequestException("Food already accepted");

        request.setStatus(FoodRequestStatus.ACCEPTED);
        requestRepo.save(request);

        // Reject other requests
        List<FoodRequest> allRequests =
                requestRepo.findByFoodId(request.getFoodId());

        for (FoodRequest other : allRequests) {
            if (!other.getId().equals(requestId)) {
                other.setStatus(FoodRequestStatus.REJECTED);
                requestRepo.save(other);
            }
        }

        food.setStatus(FoodStatus.ACCEPTED);
        foodRepository.save(food);

        return mapToDTO(request);
    }

    // ---------------- REJECT REQUEST ----------------
    public FoodRequestResponseDTO rejectRequest(String requestId, String currentUser) {

        FoodRequest request = requestRepo.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Request not found"));

        if (!request.getUploadedBy().equals(currentUser))
            throw new UnauthorizedException("You cannot reject this request");

        request.setStatus(FoodRequestStatus.REJECTED);
        requestRepo.save(request);

        return mapToDTO(request);
    }

    // ---------------- CANCEL REQUEST ----------------
    public void cancelRequest(String requestId, String requester) {

        FoodRequest request = requestRepo.findById(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Request not found"));

        if (!request.getRequestedBy().equals(requester))
            throw new UnauthorizedException("You are not allowed to cancel this request");

        if (request.getStatus() == FoodRequestStatus.ACCEPTED)
            throw new BadRequestException("Cannot cancel accepted request");

        if (request.getStatus() == FoodRequestStatus.COMPLETED)
            throw new BadRequestException("Cannot cancel completed request");

        requestRepo.delete(request);
    }

    // ---------------- GET MY REQUESTS ----------------
    public List<FoodRequestResponseDTO> getMyRequests(String username) {
        return requestRepo.findByRequestedBy(username)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ---------------- GET RECEIVED REQUESTS ----------------
    public List<FoodRequestResponseDTO> getRequestsOnMyFood(String username) {
        return requestRepo.findByUploadedBy(username)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ---------------- MAPPER ----------------
    private FoodRequestResponseDTO mapToDTO(FoodRequest request) {
        FoodRequestResponseDTO dto = new FoodRequestResponseDTO();
        dto.setId(request.getId());
        dto.setFoodId(request.getFoodId());
        dto.setRequestedBy(request.getRequestedBy());
        dto.setUploadedBy(request.getUploadedBy());
        dto.setStatus(request.getStatus().name());
        return dto;
    }
}