package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.MealRequest;
import com.mealapp.backend.dto.MealResponse;
import com.mealapp.backend.entity.Meal;
import org.springframework.stereotype.Component;

@Component
public class MealMapper {

    public Meal toEntity(MealRequest request) {

        if (request == null) {
            return null;
        }

        return Meal.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .calories(request.getCalories())
                .category(request.getCategory())
                .imageUrl(request.getImageUrl())
                .build();
    }

    public MealResponse toResponse(Meal meal) {

        if (meal == null) {
            return null;
        }

        return MealResponse.builder()
                .id(meal.getId())
                .name(meal.getName())
                .description(meal.getDescription())
                .price(meal.getPrice())
                .calories(meal.getCalories())
                .category(meal.getCategory())
                .imageUrl(meal.getImageUrl())
                .available(meal.getAvailable())
                .build();
    }

    public void updateEntity(Meal meal, MealRequest request) {

        meal.setName(request.getName());
        meal.setDescription(request.getDescription());
        meal.setPrice(request.getPrice());
        meal.setCalories(request.getCalories());
        meal.setCategory(request.getCategory());
        meal.setImageUrl(request.getImageUrl());
    }
}