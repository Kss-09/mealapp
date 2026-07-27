package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.ReviewRequest;
import com.mealapp.backend.dto.ReviewResponse;
import com.mealapp.backend.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public Review toEntity(
            ReviewRequest request){

        return Review.builder()
                .mealId(request.getMealId())
                .rating(request.getRating())
                .comment(request.getComment())
                .build();
    }

    public ReviewResponse toResponse(
            Review review,
            String userName){

        return ReviewResponse.builder()
                .id(review.getId())
                .userName(userName)
                .rating(review.getRating())
                .comment(review.getComment())
                .build();
    }

}