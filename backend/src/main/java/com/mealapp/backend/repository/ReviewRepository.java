package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReviewRepository
        extends MongoRepository<Review,String> {

    List<Review> findByRestaurantId(String restaurantId);

    List<Review> findByMealId(String mealId);

    boolean existsByUserIdAndMealId(
            String userId,
            String mealId
    );
}