package com.mealapp.backend.controller;

import com.mealapp.backend.dto.MealRequest;
import com.mealapp.backend.dto.MealResponse;
import com.mealapp.backend.service.interfaces.MealService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
@RequiredArgsConstructor

public class MealController {

    private final MealService mealService;

    @PostMapping
    @PreAuthorize("hasRole('RESTAURANT')")
    public MealResponse addMeal(

            @Valid
            @RequestBody
            MealRequest request
    ) {

        return mealService.addMeal(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('RESTAURANT')")
    public List<MealResponse> getMyMeals() {

        return mealService.getMyMeals();
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<MealResponse> getMealsByRestaurant(

            @PathVariable
            String restaurantId
    ) {

        return mealService.getMealsByRestaurant(
                restaurantId
        );
    }
}
