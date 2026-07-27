package com.mealapp.backend.controller;

import com.mealapp.backend.dto.SubscriptionRequest;
import com.mealapp.backend.dto.SubscriptionResponse;
import com.mealapp.backend.service.interfaces.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public SubscriptionResponse createSubscription(

            @Valid
            @RequestBody
            SubscriptionRequest request){

        return subscriptionService
                .createSubscription(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<SubscriptionResponse> getMySubscriptions(){

        return subscriptionService
                .getMySubscriptions();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public SubscriptionResponse getSubscription(
            @PathVariable String id){

        return subscriptionService
                .getSubscriptionById(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public void cancelSubscription(
            @PathVariable String id){

        subscriptionService.cancelSubscription(id);
    }
}