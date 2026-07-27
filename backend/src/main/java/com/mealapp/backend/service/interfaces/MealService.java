package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.MealRequest;
import com.mealapp.backend.dto.MealResponse;

import java.util.List;

public interface MealService {

    MealResponse addMeal(MealRequest request);

    List<MealResponse> getMyMeals();

    List<MealResponse> getMealsByRestaurant(String restaurantId);

}