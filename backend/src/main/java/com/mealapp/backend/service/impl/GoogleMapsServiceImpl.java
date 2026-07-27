package com.mealapp.backend.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mealapp.backend.dto.DistanceMatrixResponse;
import com.mealapp.backend.service.interfaces.GoogleMapsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class GoogleMapsServiceImpl
        implements GoogleMapsService {

    @Value("${google.maps.api-key}")
    private String apiKey;

    private final RestTemplate restTemplate;

    private final ObjectMapper objectMapper;

    @Override
    public DistanceMatrixResponse getDistance(

            double originLat,

            double originLng,

            double destinationLat,

            double destinationLng){

        try{

            String url =
                    "https://maps.googleapis.com/maps/api/distancematrix/json"
                            + "?origins="
                            + originLat + "," + originLng
                            + "&destinations="
                            + destinationLat + "," + destinationLng
                            + "&key="
                            + apiKey;

            String response =
                    restTemplate.getForObject(
                            url,
                            String.class
                    );

            JsonNode root =
                    objectMapper.readTree(response);

            JsonNode element =
                    root.path("rows")
                            .get(0)
                            .path("elements")
                            .get(0);

            double distance =
                    element.path("distance")
                            .path("value")
                            .asDouble() / 1000;

            int duration =
                    element.path("duration")
                            .path("value")
                            .asInt() / 60;

            return DistanceMatrixResponse
                    .builder()
                    .distanceKm(distance)
                    .durationMinutes(duration)
                    .build();

        }catch(Exception e){

            throw new RuntimeException(
                    "Unable to connect Google Maps API"
            );
        }

    }

}