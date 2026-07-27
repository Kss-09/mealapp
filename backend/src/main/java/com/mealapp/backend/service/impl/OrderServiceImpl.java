package com.mealapp.backend.service.impl;

import com.mealapp.backend.dto.OrderRequest;
import com.mealapp.backend.dto.OrderResponse;
import com.mealapp.backend.entity.Meal;
import com.mealapp.backend.entity.Order;
import com.mealapp.backend.entity.Restaurant;
import com.mealapp.backend.entity.User;
import com.mealapp.backend.enums.OrderStatus;
import com.mealapp.backend.repository.MealRepository;
import com.mealapp.backend.repository.OrderRepository;
import com.mealapp.backend.repository.RestaurantRepository;
import com.mealapp.backend.repository.UserRepository;
import com.mealapp.backend.service.interfaces.OrderService;
import com.mealapp.backend.util.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor

public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final MealRepository mealRepository;

    private final UserRepository userRepository;

    private final RestaurantRepository restaurantRepository;

    private final AuthUtil authUtil;

    public OrderResponse placeOrder(
            OrderRequest request
    ) {

        String email = authUtil.getCurrentUserEmail();

        User customer = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        Meal meal = mealRepository.findById(request.getMealId())

                .orElseThrow(() ->
                        new RuntimeException("Meal not found")
                );

        double totalPrice =
                meal.getPrice() * request.getQuantity();

        Order order = Order.builder()

                .customerId(customer.getId())

                .restaurantId(meal.getRestaurantId())

                .mealId(meal.getId())

                .quantity(request.getQuantity())

                .totalPrice(totalPrice)

                .status(OrderStatus.PLACED)

                .createdAt(LocalDateTime.now())

                .build();

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    public List<OrderResponse> getMyOrders() {

        String email = authUtil.getCurrentUserEmail();

        User customer = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        List<Order> orders = orderRepository

                .findByCustomerId(customer.getId());

        return orders.stream()

                .map(this::mapToResponse)

                .toList();
    }

    public List<OrderResponse> getRestaurantOrders() {

        String email = authUtil.getCurrentUserEmail();

        User restaurantUser = userRepository.findByEmail(email)

                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        Restaurant restaurant = restaurantRepository

                .findByOwnerId(restaurantUser.getId())

                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found")
                );

        List<Order> orders = orderRepository

                .findByRestaurantId(restaurant.getId());

        return orders.stream()

                .map(this::mapToResponse)

                .toList();
    }

    public OrderResponse updateOrderStatus(
            String orderId,
            OrderStatus status
    ) {

        Order order = orderRepository.findById(orderId)

                .orElseThrow(() ->
                        new RuntimeException("Order not found")
                );

        order.setStatus(status);

        Order updatedOrder = orderRepository.save(order);

        return mapToResponse(updatedOrder);
    }

    private OrderResponse mapToResponse(Order order) {

        return OrderResponse.builder()

                .id(order.getId())

                .mealId(order.getMealId())

                .quantity(order.getQuantity())

                .totalPrice(order.getTotalPrice())

                .status(order.getStatus())

                .build();
    }
}