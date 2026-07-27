package com.mealapp.backend.scheduler;

import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Order;
import com.mealapp.backend.entity.Subscription;
import com.mealapp.backend.enums.OrderStatus;
import com.mealapp.backend.enums.SubscriptionStatus;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.OrderRepository;
import com.mealapp.backend.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubscriptionScheduler {

    private final SubscriptionRepository subscriptionRepository;

    private final MealRepository mealRepository;

    private final OrderRepository orderRepository;

    @Scheduled(cron = "0 0 8 * * *")
    public void createDailyOrders() {

        log.info("Subscription scheduler started");

        subscriptionRepository
                .findByStatus(SubscriptionStatus.ACTIVE)
                .forEach(this::createOrder);

        log.info("Subscription scheduler finished");
    }

    private void createOrder(
            Subscription subscription){

        if(subscription.getEndDate().isBefore(LocalDate.now())){
            return;
        }

        Meal meal =
                mealRepository.findById(
                                subscription.getMealId())
                        .orElse(null);

        if(meal == null){
            return;
        }

        Order order = Order.builder()

                .customerId(subscription.getUserId())

                .restaurantId(subscription.getRestaurantId())

                .mealId(subscription.getMealId())

                .quantity(1)

                .totalPrice(meal.getPrice())

                .status(OrderStatus.PLACED)

                .trackingEnabled(false)

                .createdAt(java.time.LocalDateTime.now())

                .build();

        orderRepository.save(order);
    }

}