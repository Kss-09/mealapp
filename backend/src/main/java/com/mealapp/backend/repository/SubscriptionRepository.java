package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Subscription;
import com.mealapp.backend.enums.SubscriptionStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SubscriptionRepository
        extends MongoRepository<Subscription,String> {

    List<Subscription> findByUserId(String userId);

    List<Subscription> findByStatus(
            SubscriptionStatus status
    );

}