package com.mealapp.backend.dto;

import com.mealapp.backend.enums.PriceCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class RestaurantResponse {

    private String id;

    private String restaurantName;

    private String description;

    private String address;

    private String cuisineType;

    private Double rating;

    private Integer totalReviews;

    private Boolean approved;

    private Boolean isOpen;

    private Double latitude;

    private Double longitude;

    private Integer deliveryTime;

    private Double deliveryFee;

    private PriceCategory priceCategory;

    private String phone;

    private String logoUrl;

    private String bannerUrl;
}