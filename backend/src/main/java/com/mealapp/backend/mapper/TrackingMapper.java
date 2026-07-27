package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.TrackingRequest;
import com.mealapp.backend.dto.TrackingResponse;
import com.mealapp.backend.entity.TrackingLocation;
import org.springframework.stereotype.Component;

@Component
public class TrackingMapper {

    public TrackingLocation toEntity(TrackingRequest request){

        return TrackingLocation.builder()
                .orderId(request.getOrderId())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .speed(request.getSpeed())
                .heading(request.getHeading())
                .build();
    }

    public TrackingResponse toResponse(
            TrackingLocation tracking,
            Double distanceRemaining,
            Integer etaMinutes){

        return TrackingResponse.builder()
                .orderId(tracking.getOrderId())
                .latitude(tracking.getLatitude())
                .longitude(tracking.getLongitude())
                .speed(tracking.getSpeed())
                .heading(tracking.getHeading())
                .status(tracking.getStatus())
                .distanceRemaining(distanceRemaining)
                .etaMinutes(etaMinutes)
                .build();
    }
}