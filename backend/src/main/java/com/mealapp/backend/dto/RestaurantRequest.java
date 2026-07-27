package com.mealapp.backend.dto;

import com.mealapp.backend.enums.PriceCategory;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RestaurantRequest {

    @NotBlank(message = "Restaurant name is required")
    private String restaurantName;

    private String description;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Cuisine type is required")
    private String cuisineType;

    private Double latitude;

    private Double longitude;

    private Integer deliveryTime;

    private Double deliveryFee;

    private PriceCategory priceCategory;

    private String phone;

    private String openingTime;

    private String closingTime;

    private String logoUrl;

    private String bannerUrl;
}