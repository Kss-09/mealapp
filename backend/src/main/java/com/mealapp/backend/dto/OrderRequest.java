package com.mealapp.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class OrderRequest {

    @NotBlank(message = "Meal ID is required")
    private String mealId;

    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
}