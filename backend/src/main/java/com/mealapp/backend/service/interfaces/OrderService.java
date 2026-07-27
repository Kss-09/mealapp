package com.mealapp.backend.service.interfaces;

import com.mealapp.backend.dto.order.OrderRequest;
import com.mealapp.backend.dto.order.OrderResponse;
import com.mealapp.backend.enums.OrderStatus;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(OrderRequest request);

    OrderResponse updateOrderStatus(String orderId, OrderStatus status);

    OrderResponse getOrderById(String orderId);

    List<OrderResponse> getOrdersByCustomer(String customerId);

    List<OrderResponse> getOrdersByRestaurant(String restaurantId);

    List<OrderResponse> getAllOrders();

    void cancelOrder(String orderId);
}