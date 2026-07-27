package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.RestaurantRequest;
import com.mealapp.backend.dto.RestaurantResponse;
import com.mealapp.backend.entity.Restaurant;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RestaurantMapper {

    public Restaurant toEntity(RestaurantRequest request) {

        return Restaurant.builder()
                .restaurantName(request.getRestaurantName())
                .description(request.getDescription())
                .address(request.getAddress())
                .cuisineType(request.getCuisineType())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .deliveryTime(request.getDeliveryTime())
                .deliveryFee(request.getDeliveryFee())
                .priceCategory(
                        request.getPriceCategory() == null
                                ? null
                                : request.getPriceCategory().name()
                )
                .phone(request.getPhone())
                .logoUrl(request.getLogoUrl())
                .bannerUrl(request.getBannerUrl())
                .openingTime(request.getOpeningTime())
                .closingTime(request.getClosingTime())
                .build();
    }

    public RestaurantResponse toResponse(Restaurant restaurant) {

        return RestaurantResponse.builder()
                .id(restaurant.getId())
                .restaurantName(restaurant.getRestaurantName())
                .description(restaurant.getDescription())
                .address(restaurant.getAddress())
                .cuisineType(restaurant.getCuisineType())
                .rating(restaurant.getRating())
                .totalReviews(restaurant.getTotalReviews())
                .approved(restaurant.getApproved())
                .isOpen(restaurant.getIsOpen())
                .latitude(restaurant.getLatitude())
                .longitude(restaurant.getLongitude())
                .deliveryTime(restaurant.getDeliveryTime())
                .deliveryFee(restaurant.getDeliveryFee())
                .priceCategory(
                        restaurant.getPriceCategory() == null
                                ? null
                                : com.mealapp.backend.enums.PriceCategory.valueOf(
                                restaurant.getPriceCategory())
                )
                .phone(restaurant.getPhone())
                .logoUrl(restaurant.getLogoUrl())
                .bannerUrl(restaurant.getBannerUrl())
                .build();
    }

    public List<RestaurantResponse> toResponseList(
            List<Restaurant> restaurants){

        return restaurants.stream()
                .map(this::toResponse)
                .toList();
    }
}