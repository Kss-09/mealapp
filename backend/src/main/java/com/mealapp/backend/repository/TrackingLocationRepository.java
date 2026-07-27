package com.mealapp.backend.repository;

import com.mealapp.backend.entity.TrackingLocation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TrackingLocationRepository
        extends MongoRepository<TrackingLocation,String> {

    Optional<TrackingLocation> findByOrderId(
            String orderId
    );

}