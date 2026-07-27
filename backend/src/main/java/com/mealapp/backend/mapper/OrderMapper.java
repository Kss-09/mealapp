package com.mealapp.backend.mapper;

import com.mealapp.backend.dto.OrderRequest;
import com.mealapp.backend.dto.OrderResponse;
import com.mealapp.backend.entity.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toEntity(OrderRequest request) {

        if (request == null) {
            return null;
        }

        return Order.builder()
                .mealId(request.getMealId())
                .quantity(request.getQuantity())
                .build();
    }

    public OrderResponse toResponse(Order order) {

        if (order == null) {
            return null;
        }

        return OrderResponse.builder()
                .id(order.getId())
                .mealId(order.getMealId())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .build();
    }

    public void updateEntity(Order order, OrderRequest request) {

        order.setMealId(request.getMealId());
        order.setQuantity(request.getQuantity());
    }
}