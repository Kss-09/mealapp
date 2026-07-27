package com.mealapp.backend.dto;

import com.mealapp.backend.enums.PriceCategory;
import lombok.Data;

@Data
public class RestaurantSearchRequest {

    private String keyword;

    private String cuisine;

    private Double minRating;

    private PriceCategory priceCategory;

    private Boolean openNow;

    private String sortBy = "rating";

    private Integer page = 0;

    private Integer size = 10;
}