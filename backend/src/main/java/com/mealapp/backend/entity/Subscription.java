package com.mealapp.backend.entity;

import com.mealapp.backend.enums.MealType;
import com.mealapp.backend.enums.SubscriptionStatus;
import com.mealapp.backend.enums.SubscriptionType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Document(collection = "subscriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Subscription {

    @Id
    private String id;

    @Indexed
    private String userId;

    @Indexed
    private String restaurantId;

    @Indexed
    private String mealId;

    private MealType mealType;

    private SubscriptionType subscriptionType;

    private SubscriptionStatus status;

    private LocalDate startDate;

    private LocalDate endDate;

    private LocalTime deliveryTime;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;
}