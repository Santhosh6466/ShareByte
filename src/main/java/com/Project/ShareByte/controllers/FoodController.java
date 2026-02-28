package com.Project.ShareByte.controllers;

import com.Project.ShareByte.Repo.UserRepository;
import com.Project.ShareByte.models.Food;
import com.Project.ShareByte.models.User;
import com.Project.ShareByte.services.FoodNearbyService;
import com.Project.ShareByte.services.FoodService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/food")
@RequiredArgsConstructor
public class FoodController {

    @Autowired
    private FoodService foodService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private FoodNearbyService foodNearbyService;

    @PostMapping(
            value = "/add",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> addFood(
            @RequestPart("food") String foodJson,
            @RequestPart("image") MultipartFile image
    ) throws IOException {

        Food food = objectMapper.readValue(foodJson, Food.class);

        String username = SecurityContextHolder
                .getContext().getAuthentication().getName();

        food.setUploadedBy(username);

        String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
        Path path = Paths.get("uploads/" + fileName);

        Files.createDirectories(path.getParent());
        Files.write(path, image.getBytes());

        food.setPhotoUrl("/food/uploads/" + fileName);

        return ResponseEntity.ok(foodService.addFood(food));
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(foodService.getAllFood());
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyFood() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok(foodService.getFoodByUser(username));
    }

    @DeleteMapping("deleteById/{id}")
    public ResponseEntity<?> deleteFoodById(@PathVariable String id){
        foodService.deleteFoodById(id);
        return ResponseEntity.ok("Food deleted successfully");
    }

    @GetMapping("/uploads/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) throws IOException {

        Path path = Paths.get("uploads").resolve(filename);
        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @GetMapping("/nearby")
    public ResponseEntity<List<Food>> getNearbyFood(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "5") double radius
    ) {
        return ResponseEntity.ok(
                foodNearbyService.findNearbyFood(lat, lng, radius)
        );
    }
}