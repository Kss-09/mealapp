package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.DistanceMatrixResponse;

public interface GoogleMapsService {

    DistanceMatrixResponse getDistance(

            double originLat,

            double originLng,

            double destinationLat,

            double destinationLng

    );

}