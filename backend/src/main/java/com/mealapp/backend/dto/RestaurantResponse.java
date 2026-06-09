package com.mealapp.backend.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor

public class RestaurantResponse {

    private String id;

    private String restaurantName;

    private String description;

    private String address;

    private String cuisineType;

    private Double rating;

    private Boolean approved;
}