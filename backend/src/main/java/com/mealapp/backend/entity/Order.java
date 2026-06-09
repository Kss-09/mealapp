package com.mealapp.backend.entity;

import com.mealapp.backend.enums.OrderStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "orders")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Order {

    @Id
    private String id;

    private String customerId;

    private String restaurantId;

    private String mealId;

    private Integer quantity;

    private Double totalPrice;

    private OrderStatus status;

    private LocalDateTime createdAt;
}