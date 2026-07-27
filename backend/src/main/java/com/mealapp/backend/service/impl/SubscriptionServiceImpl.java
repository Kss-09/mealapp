package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.SubscriptionRequest;
import com.mealapp.backend.dto.SubscriptionResponse;
import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.Subscription;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.enums.SubscriptionStatus;
import com.mealapp.backend.enums.SubscriptionType;
import com.mealapp.backend.mapper.SubscriptionMapper;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.SubscriptionRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.SubscriptionService;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl
        implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final MealRepository mealRepository;
    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;
    private final SubscriptionMapper subscriptionMapper;
    private final AuthUtil authUtil;

    @Override
    public SubscriptionResponse createSubscription(
            SubscriptionRequest request) {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Meal meal = mealRepository.findById(request.getMealId())
                .orElseThrow(() ->
                        new RuntimeException("Meal not found"));

        Restaurant restaurant =
                restaurantRepository.findById(
                                meal.getRestaurantId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Restaurant not found"));

        Subscription subscription =
                subscriptionMapper.toEntity(request);

        subscription.setUserId(user.getId());
        subscription.setRestaurantId(restaurant.getId());
        subscription.setStatus(
                SubscriptionStatus.ACTIVE
        );

        switch (request.getSubscriptionType()) {

            case DAILY ->
                    subscription.setEndDate(
                            request.getStartDate()
                                    .plusDays(1));

            case WEEKLY ->
                    subscription.setEndDate(
                            request.getStartDate()
                                    .plusWeeks(1));

            case MONTHLY ->
                    subscription.setEndDate(
                            request.getStartDate()
                                    .plusMonths(1));
        }

        return subscriptionMapper.toResponse(
                subscriptionRepository.save(subscription)
        );
    }

    @Override
    public List<SubscriptionResponse> getMySubscriptions() {

        String email = authUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return subscriptionRepository
                .findByUserId(user.getId())
                .stream()
                .map(subscriptionMapper::toResponse)
                .toList();
    }

    @Override
    public SubscriptionResponse getSubscriptionById(
            String id) {

        Subscription subscription =
                subscriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Subscription not found"));

        return subscriptionMapper.toResponse(
                subscription);
    }

    @Override
    public void cancelSubscription(String id) {

        Subscription subscription =
                subscriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Subscription not found"));

        subscription.setStatus(
                SubscriptionStatus.CANCELLED);

        subscriptionRepository.save(subscription);
    }

}