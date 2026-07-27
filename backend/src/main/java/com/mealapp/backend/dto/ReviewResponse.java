package com.mealapp.backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReviewResponse {

    private String id;

    private String userName;

    private Integer rating;

    private String comment;
}