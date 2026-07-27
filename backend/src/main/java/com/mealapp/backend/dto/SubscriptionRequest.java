package com.mealapp.backend.dto;

import com.mealapp.backend.enums.MealType;
import com.mealapp.backend.enums.SubscriptionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class SubscriptionRequest {

    @NotBlank
    private String mealId;

    @NotNull
    private MealType mealType;

    @NotNull
    private SubscriptionType subscriptionType;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalTime deliveryTime;

}