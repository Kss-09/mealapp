package com.mealapp.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data

public class MealRequest {

    @NotBlank(message = "Meal name is required")
    private String name;

    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;

    @Positive(message = "Calories must be positive")
    private Integer calories;

    @NotBlank(message = "Category is required")
    private String category;

    private String imageUrl;
}