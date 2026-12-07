package com.FullStack.Delivery_Management_Platform.service;

import com.FullStack.Delivery_Management_Platform.dto.order.OrderRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.order.OrderResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;

import java.util.List;

public interface OrderService
{
    OrderResponseDTO placeOrder(OrderRequestDTO request);

    List<OrderResponseDTO> getOrdersByUser(Long userId);

    List<OrderResponseDTO> getAllOrders();

    OrderResponseDTO updateOrderStatus(Long orderId, OrderStatus status);

    void cancelOrder(Long orderId);
}
