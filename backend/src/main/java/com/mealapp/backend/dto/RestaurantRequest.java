package com.mealapp.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RestaurantRequest {
    @NotBlank(message = "Restaurant name is required")
    private String restaurantName;

    private String description;

    @NotBlank(message = "Address is requied")
    private String address;

    @NotBlank(message = "Cuisine type is required")
    private String cuisineType;
}
