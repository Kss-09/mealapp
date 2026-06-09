package com.mealapp.backend.service;

import com.mealapp.backend.dto.*;
import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class MealService {

    private final MealRepository mealRepository;

    private final RestaurantRepository restaurantRepository;

    private final UserRepository userRepository;

    private final AuthUtil authUtil;

    public MealResponse addMeal(

            MealRequest request
    ) {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        Restaurant restaurant = restaurantRepository

                .findByOwnerId(user.getId())

                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found")
                );

        Meal meal = Meal.builder()

                .restaurantId(restaurant.getId())

                .name(request.getName())

                .description(request.getDescription())

                .price(request.getPrice())

                .calories(request.getCalories())

                .category(request.getCategory())

                .imageUrl(request.getImageUrl())

                .available(true)

                .createdAt(LocalDateTime.now())

                .build();

        Meal savedMeal = mealRepository.save(meal);

        return mapToResponse(savedMeal);
    }

    public List<MealResponse> getMyMeals() {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        Restaurant restaurant = restaurantRepository

                .findByOwnerId(user.getId())

                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found")
                );

        List<Meal> meals = mealRepository

                .findByRestaurantId(restaurant.getId());

        return meals.stream()

                .map(this::mapToResponse)

                .toList();
    }

    public List<MealResponse> getMealsByRestaurant(

            String restaurantId
    ) {

        List<Meal> meals = mealRepository

                .findByRestaurantId(restaurantId);

        return meals.stream()

                .map(this::mapToResponse)

                .toList();
    }

    private MealResponse mapToResponse(Meal meal) {

        return MealResponse.builder()

                .id(meal.getId())

                .name(meal.getName())

                .description(meal.getDescription())

                .price(meal.getPrice())

                .calories(meal.getCalories())

                .category(meal.getCategory())

                .imageUrl(meal.getImageUrl())

                .available(meal.getAvailable())

                .build();
    }
}
