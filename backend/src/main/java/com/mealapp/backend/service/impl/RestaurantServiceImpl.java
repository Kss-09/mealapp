package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.RestaurantRequest;
import com.mealapp.backend.dto.RestaurantResponse;
import com.mealapp.backend.dto.RestaurantSearchRequest;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.enums.Role;
import com.mealapp.backend.exception.RestaurantAlreadyExistsException;
import com.mealapp.backend.mapper.RestaurantMapper;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.RestaurantService;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;
    private final AuthUtil authUtil;
    private final RestaurantMapper restaurantMapper;

    @CacheEvict(
            value = {
                    "restaurants",
                    "restaurantSearch"
            },
            allEntries = true
    )
    @Override
    public RestaurantResponse createRestaurant(RestaurantRequest request) {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.RESTAURANT) {
            throw new RuntimeException("Only restaurant users can create restaurants");
        }

        if (restaurantRepository.findByOwnerId(user.getId()).isPresent()) {
            throw new RestaurantAlreadyExistsException(
                    "Restaurant already exists for this user"
            );
        }

        Restaurant restaurant = restaurantMapper.toEntity(request);

        restaurant.setOwnerId(user.getId());
        restaurant.setApproved(false);
        restaurant.setRating(0.0);
        restaurant.setTotalReviews(0);
        restaurant.setCreatedAt(LocalDateTime.now());

        Restaurant saved = restaurantRepository.save(restaurant);

        return restaurantMapper.toResponse(saved);
    }

    @Override
    public RestaurantResponse getMyRestaurant() {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Restaurant restaurant = restaurantRepository
                .findByOwnerId(user.getId())
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        return restaurantMapper.toResponse(restaurant);
    }

    @Cacheable("restaurants")
    @Override
    public List<RestaurantResponse> getAllRestaurants() {

        return restaurantMapper.toResponseList(
                restaurantRepository.findByApprovedTrue()
        );
    }

    @Cacheable(
            value = "restaurantSearch",
            key = "#request.keyword + '-' + #request.cuisine + '-' + #request.page + '-' + #request.size"
    )
    @Override
    public List<RestaurantResponse> searchRestaurants(
            RestaurantSearchRequest request
    ) {

        List<Restaurant> restaurants =
                restaurantRepository.searchRestaurants(request);

        return restaurantMapper.toResponseList(restaurants);
    }

    @Override
    public List<RestaurantResponse> getTopRatedRestaurants() {

        return restaurantMapper.toResponseList(

                restaurantRepository
                        .findTop10ByApprovedTrueOrderByRatingDesc()

        );
    }
}