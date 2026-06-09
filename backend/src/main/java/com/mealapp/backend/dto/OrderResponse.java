package com.mealapp.backend.dto;

import com.mealapp.backend.enums.OrderStatus;
import lombok.*;

@Data
@Builder
@AllArgsConstructor

public class OrderResponse {

    private String id;

    private String mealId;

    private Integer quantity;

    private Double totalPrice;

    private OrderStatus status;
}