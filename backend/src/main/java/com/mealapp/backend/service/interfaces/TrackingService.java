package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.TrackingRequest;
import com.mealapp.backend.dto.TrackingResponse;

public interface TrackingService {

    TrackingResponse updateLocation(
            TrackingRequest request
    );

    TrackingResponse getTracking(
            String orderId
    );
}