package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface RestaurantRepository extends MongoRepository<Restaurant, String> {

    Optional<Restaurant> findByOwnerId(String ownerId);
}
