package com.mealapp.backend.service;

import com.mealapp.backend.dto.*;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.enums.Role;
import com.mealapp.backend.exception.RestaurantAlreadyExistsException;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor

public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    private final UserRepository userRepository;

    private final AuthUtil authUtil;

    public RestaurantResponse createRestaurant(

            RestaurantRequest request
    ) {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        if (user.getRole() != Role.RESTAURANT) {

            throw new RuntimeException(
                    "Only restaurant users can create restaurants"
            );
        }

        boolean alreadyExists = restaurantRepository

                .findByOwnerId(user.getId())

                .isPresent();

        if (alreadyExists) {

            throw new RestaurantAlreadyExistsException(
                    "Restaurant already exists for this user"
            );
        }

        Restaurant restaurant = Restaurant.builder()

                .ownerId(user.getId())

                .restaurantName(request.getRestaurantName())

                .description(request.getDescription())

                .address(request.getAddress())

                .cuisineType(request.getCuisineType())

                .rating(0.0)

                .approved(false)

                .createdAt(LocalDateTime.now())

                .build();

        Restaurant savedRestaurant =
                restaurantRepository.save(restaurant);

        return RestaurantResponse.builder()

                .id(savedRestaurant.getId())

                .restaurantName(savedRestaurant.getRestaurantName())

                .description(savedRestaurant.getDescription())

                .address(savedRestaurant.getAddress())

                .cuisineType(savedRestaurant.getCuisineType())

                .rating(savedRestaurant.getRating())

                .approved(savedRestaurant.getApproved())

                .build();
    }

    public RestaurantResponse getMyRestaurant() {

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

        return RestaurantResponse.builder()

                .id(restaurant.getId())

                .restaurantName(restaurant.getRestaurantName())

                .description(restaurant.getDescription())

                .address(restaurant.getAddress())

                .cuisineType(restaurant.getCuisineType())

                .rating(restaurant.getRating())

                .approved(restaurant.getApproved())

                .build();
    }
}