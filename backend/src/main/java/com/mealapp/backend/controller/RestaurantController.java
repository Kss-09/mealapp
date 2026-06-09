package com.mealapp.backend.controller;

import com.mealapp.backend.dto.RestaurantRequest;
import com.mealapp.backend.dto.RestaurantResponse;
import com.mealapp.backend.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor

public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping
    @PreAuthorize("hasRole('RESTAURANT')")
    public RestaurantResponse createRestaurant(

            @Valid
            @RequestBody
            RestaurantRequest request
    ) {

        return restaurantService.createRestaurant(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('RESTAURANT')")
    public RestaurantResponse getMyRestaurant() {

        return restaurantService.getMyRestaurant();
    }
}