package com.mealapp.backend.entity;

import com.mealapp.backend.enums.OrderStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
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

    @Indexed
    private String customerId;

    @Indexed
    private String restaurantId;

    @Indexed
    private String mealId;

    private Integer quantity;

    private Double totalPrice;

    @Builder.Default
    private OrderStatus status = OrderStatus.PLACED;

    // Driver assigned after restaurant accepts order
    @Indexed
    private String driverId;

    private String deliveryAddress;

    private Double deliveryLatitude;

    private Double deliveryLongitude;

    private Integer estimatedDeliveryTime;

    @Builder.Default
    private Boolean trackingEnabled = false;

    private String paymentMethod;

    private String paymentStatus;

    private String deliveryInstructions;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt;

    private String subscriptionId;

    private LocalDate orderDate;

    private String trackingId;

    private String driverName;

    private String driverPhone;

    private Double currentLatitude;

    private Double currentLongitude;

    private Double distanceRemaining;

    private Integer etaMinutes;
}