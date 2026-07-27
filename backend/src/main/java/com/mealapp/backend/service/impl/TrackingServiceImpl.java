package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.TrackingRequest;
import com.mealapp.backend.dto.TrackingResponse;
import com.mealapp.backend.entity.Order;
import com.mealapp.backend.entity.TrackingLocation;
import com.mealapp.backend.enums.TrackingStatus;
import com.mealapp.backend.mapper.TrackingMapper;
import com.mealapp.backend.repository.OrderRepository;
import com.mealapp.backend.repository.TrackingLocationRepository;
import com.mealapp.backend.service.interfaces.GoogleMapsService;
import com.mealapp.backend.service.interfaces.TrackingService;
import com.mealapp.backend.dto.DistanceMatrixResponse;
import com.mealapp.backend.util.DistanceCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingServiceImpl
        implements TrackingService {

    private final TrackingLocationRepository trackingRepository;

    private final OrderRepository orderRepository;

    private final TrackingMapper trackingMapper;

    private final DistanceCalculator distanceCalculator;

    private final GoogleMapsService googleMapsService;

    @Override
    public TrackingResponse updateLocation(
            TrackingRequest request) {

        Order order = orderRepository.findById(
                        request.getOrderId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found"));

        TrackingLocation tracking =
                trackingRepository.findByOrderId(
                                request.getOrderId())
                        .orElse(new TrackingLocation());

        tracking.setOrderId(order.getId());

        tracking.setDriverId(order.getDriverId());

        tracking.setLatitude(request.getLatitude());

        tracking.setLongitude(request.getLongitude());

        tracking.setSpeed(request.getSpeed());

        tracking.setHeading(request.getHeading());

        tracking.setStatus(TrackingStatus.ON_THE_WAY);

        tracking = trackingRepository.save(tracking);

        order.setCurrentLatitude(request.getLatitude());

        order.setCurrentLongitude(request.getLongitude());

        orderRepository.save(order);

        DistanceMatrixResponse matrix =
                googleMapsService.getDistance(
                        request.getLatitude(),
                        request.getLongitude(),
                        order.getDeliveryLatitude(),
                        order.getDeliveryLongitude()
                );

        order.setCurrentLatitude(request.getLatitude());
        order.setCurrentLongitude(request.getLongitude());

        order.setDistanceRemaining(matrix.getDistanceKm());
        order.setEtaMinutes(matrix.getDurationMinutes());

        orderRepository.save(order);

        return trackingMapper.toResponse(
                tracking,
                matrix.getDistanceKm(),
                matrix.getDurationMinutes()
        );
    }

    @Override
    public TrackingResponse getTracking(String orderId) {

        TrackingLocation tracking = trackingRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Tracking not found"));

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return trackingMapper.toResponse(
                tracking,
                order.getDistanceRemaining(),
                order.getEtaMinutes()
        );
    }
}
