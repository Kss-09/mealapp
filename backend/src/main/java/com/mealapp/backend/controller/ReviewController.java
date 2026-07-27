package com.mealapp.backend.controller;

import com.mealapp.backend.dto.ReviewRequest;
import com.mealapp.backend.dto.ReviewResponse;
import com.mealapp.backend.service.interfaces.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ReviewResponse addReview(

            @Valid
            @RequestBody
            ReviewRequest request){

        return reviewService.addReview(request);
    }

    @GetMapping("/{restaurantId}")
    public List<ReviewResponse> getRestaurantReviews(

            @PathVariable
            String restaurantId){

        return reviewService.getRestaurantReviews(
                restaurantId);
    }

}