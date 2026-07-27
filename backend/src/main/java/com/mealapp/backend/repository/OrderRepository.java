package com.mealapp.backend.repository;

import com.mealapp.backend.entity.Order;
import com.mealapp.backend.enums.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository
        extends MongoRepository<Order, String> {

    List<Order> findByCustomerId(String customerId);

    List<Order> findByRestaurantId(String restaurantId);

    List<Order> findByStatus(OrderStatus status);
}