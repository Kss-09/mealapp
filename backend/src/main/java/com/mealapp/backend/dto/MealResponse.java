package com.mealapp.backend.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor

public class MealResponse {

    private String id;

    private String name;

    private String description;

    private Double price;

    private Integer calories;

    private String category;

    private String imageUrl;

    private Boolean available;
}