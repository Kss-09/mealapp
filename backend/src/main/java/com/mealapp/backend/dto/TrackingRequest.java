package com.mealapp.backend.dto;

import lombok.Data;

@Data
public class TrackingRequest {

    private String orderId;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double heading;

}