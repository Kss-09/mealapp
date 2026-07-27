package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.ReviewRequest;
import com.mealapp.backend.dto.ReviewResponse;

import java.util.List;

public interface ReviewService {

    ReviewResponse addReview(
            ReviewRequest request
    );

    List<ReviewResponse> getRestaurantReviews(
            String restaurantId
    );

}