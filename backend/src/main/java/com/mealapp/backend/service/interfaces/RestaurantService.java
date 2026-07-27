package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.RestaurantRequest;
import com.mealapp.backend.dto.RestaurantResponse;
import com.mealapp.backend.dto.RestaurantSearchRequest;

import java.util.List;

public interface RestaurantService {

    RestaurantResponse createRestaurant(RestaurantRequest request);

    RestaurantResponse getMyRestaurant();

    List<RestaurantResponse> getAllRestaurants();

    List<RestaurantResponse> searchRestaurants(
            RestaurantSearchRequest request
    );

    List<RestaurantResponse> getTopRatedRestaurants();
}