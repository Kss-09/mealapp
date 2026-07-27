package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.SubscriptionRequest;
import com.mealapp.backend.dto.SubscriptionResponse;

import java.util.List;

public interface SubscriptionService {

    SubscriptionResponse createSubscription(
            SubscriptionRequest request
    );

    List<SubscriptionResponse> getMySubscriptions();

    SubscriptionResponse getSubscriptionById(
            String id
    );

    void cancelSubscription(
            String id
    );
}