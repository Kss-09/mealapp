package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.SubscriptionRequest;
import com.mealapp.backend.dto.SubscriptionResponse;
import com.mealapp.backend.entity.Subscription;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionMapper {

    public Subscription toEntity(SubscriptionRequest request){

        return Subscription.builder()
                .mealId(request.getMealId())
                .mealType(request.getMealType())
                .subscriptionType(request.getSubscriptionType())
                .startDate(request.getStartDate())
                .deliveryTime(request.getDeliveryTime())
                .build();
    }

    public SubscriptionResponse toResponse(Subscription subscription){

        return SubscriptionResponse.builder()
                .id(subscription.getId())
                .mealId(subscription.getMealId())
                .mealType(subscription.getMealType())
                .subscriptionType(subscription.getSubscriptionType())
                .status(subscription.getStatus())
                .startDate(subscription.getStartDate())
                .endDate(subscription.getEndDate())
                .deliveryTime(subscription.getDeliveryTime())
                .build();
    }
}