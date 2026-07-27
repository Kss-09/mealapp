package com.mealapp.backend.controller;

import com.mealapp.backend.dto.OrderRequest;
import com.mealapp.backend.dto.OrderResponse;
import com.mealapp.backend.enums.OrderStatus;
import com.mealapp.backend.service.impl.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor

public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public OrderResponse placeOrder(

            @Valid
            @RequestBody
            OrderRequest request
    ) {

        return orderService.placeOrder(request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<OrderResponse> getMyOrders() {

        return orderService.getMyOrders();
    }

    @GetMapping("/restaurant")
    @PreAuthorize("hasRole('RESTAURANT')")
    public List<OrderResponse> getRestaurantOrders() {

        return orderService.getRestaurantOrders();
    }

    @PutMapping("/{orderId}/status")
    @PreAuthorize("hasRole('RESTAURANT')")
    public OrderResponse updateOrderStatus(

            @PathVariable
            String orderId,

            @RequestParam
            OrderStatus status
    ) {

        return orderService.updateOrderStatus(
                orderId,
                status
        );
    }
}