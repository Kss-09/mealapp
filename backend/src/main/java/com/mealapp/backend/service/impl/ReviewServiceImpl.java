package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.ReviewRequest;
import com.mealapp.backend.dto.ReviewResponse;
import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.Review;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.mapper.ReviewMapper;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.ReviewRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.ReviewService;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    private final MealRepository mealRepository;

    private final RestaurantRepository restaurantRepository;

    private final UserRepository userRepository;

    private final ReviewMapper reviewMapper;

    private final AuthUtil authUtil;

    @Override
    public ReviewResponse addReview(
            ReviewRequest request) {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Meal meal = mealRepository.findById(request.getMealId())
                .orElseThrow(() ->
                        new RuntimeException("Meal not found"));

        if (reviewRepository.existsByUserIdAndMealId(
                user.getId(),
                meal.getId())) {

            throw new RuntimeException(
                    "You already reviewed this meal");
        }

        Restaurant restaurant =
                restaurantRepository.findById(
                                meal.getRestaurantId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Restaurant not found"));

        Review review =
                reviewMapper.toEntity(request);

        review.setUserId(user.getId());

        review.setRestaurantId(restaurant.getId());

        review = reviewRepository.save(review);

        updateRestaurantRating(restaurant);

        return reviewMapper.toResponse(
                review,
                user.getFullName()
        );
    }

    @Override
    public List<ReviewResponse> getRestaurantReviews(
            String restaurantId) {

        return reviewRepository.findByRestaurantId(
                        restaurantId)
                .stream()
                .map(review -> {

                    User user =
                            userRepository.findById(
                                            review.getUserId())
                                    .orElse(null);

                    return reviewMapper.toResponse(
                            review,
                            user == null
                                    ? "Unknown User"
                                    : user.getFullName()
                    );

                })
                .toList();
    }

    private void updateRestaurantRating(
            Restaurant restaurant){

        List<Review> reviews =
                reviewRepository.findByRestaurantId(
                        restaurant.getId());

        if(reviews.isEmpty()){
            return;
        }

        double average =
                reviews.stream()
                        .mapToInt(Review::getRating)
                        .average()
                        .orElse(0);

        restaurant.setRating(average);

        restaurant.setTotalReviews(
                reviews.size());

        restaurantRepository.save(restaurant);
    }

}