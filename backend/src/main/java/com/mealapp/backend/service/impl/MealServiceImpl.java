package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.*;
import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.mapper.MealMapper;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.MealService;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class MealServiceImpl implements MealService {

    private final MealRepository mealRepository;

    private final RestaurantRepository restaurantRepository;

    private final UserRepository userRepository;

    private final AuthUtil authUtil;

    private final MealMapper mealMapper;

    @Override
    @CacheEvict(
            value = "meals",
            allEntries = true
    )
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

        return mealMapper.toResponse(savedMeal);
    }

    @Override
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

                .map(mealMapper::toResponse)

                .toList();
    }

    @Cacheable("meals")
    @Override
    public List<MealResponse> getMealsByRestaurant(

            String restaurantId
    ) {

        List<Meal> meals = mealRepository

                .findByRestaurantId(restaurantId);

        return meals.stream()

                .map(mealMapper::toResponse)

                .toList();
    }
}
