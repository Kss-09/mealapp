package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.repository.custom.RestaurantSearchRepository;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository
        extends MongoRepository<Restaurant, String>,
        RestaurantSearchRepository {

    Optional<Restaurant> findByOwnerId(String ownerId);

    List<Restaurant> findByApprovedTrue();

    boolean existsByRestaurantNameIgnoreCase(
            String restaurantName
    );

    List<Restaurant> findTop10ByApprovedTrueOrderByRatingDesc();

}