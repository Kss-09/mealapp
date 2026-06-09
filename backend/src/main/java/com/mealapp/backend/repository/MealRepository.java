package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Meal;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MealRepository
        extends MongoRepository<Meal, String> {

    List<Meal> findByRestaurantId(String restaurantId);
}