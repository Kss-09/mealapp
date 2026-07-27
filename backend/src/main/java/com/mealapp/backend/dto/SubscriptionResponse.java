package com.mealapp.backend.dto;

import com.mealapp.backend.enums.MealType;
import com.mealapp.backend.enums.SubscriptionStatus;
import com.mealapp.backend.enums.SubscriptionType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class SubscriptionResponse {

    private String id;

    private String mealId;

    private MealType mealType;

    private SubscriptionType subscriptionType;

    private SubscriptionStatus status;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime deliveryTime;

}