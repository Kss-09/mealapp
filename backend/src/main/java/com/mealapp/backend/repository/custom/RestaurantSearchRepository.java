package com.mealapp.backend.repository.custom;

import com.mealapp.backend.dto.RestaurantSearchRequest;
import com.mealapp.backend.entity.Restaurant;

import java.util.List;

public interface RestaurantSearchRepository {

    List<Restaurant> searchRestaurants(
            RestaurantSearchRequest request
    );

}