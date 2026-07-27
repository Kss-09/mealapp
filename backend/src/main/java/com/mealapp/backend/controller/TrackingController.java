package com.mealapp.backend.controller;

import com.mealapp.backend.dto.TrackingRequest;
import com.mealapp.backend.dto.TrackingResponse;
import com.mealapp.backend.service.interfaces.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    @PostMapping("/update")
    @PreAuthorize("hasRole('DELIVERY')")
    public TrackingResponse updateLocation(
            @RequestBody TrackingRequest request){

        return trackingService.updateLocation(request);
    }

    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('CUSTOMER','RESTAURANT','DELIVERY')")
    public TrackingResponse getTracking(
            @PathVariable String orderId){

        return trackingService.getTracking(orderId);
    }
}