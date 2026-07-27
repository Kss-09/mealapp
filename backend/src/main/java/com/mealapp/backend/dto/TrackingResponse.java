package com.mealapp.backend.dto;

import com.mealapp.backend.enums.TrackingStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrackingResponse {

    private String orderId;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double heading;

    private Double distanceRemaining;

    private Integer etaMinutes;

    private TrackingStatus status;

}