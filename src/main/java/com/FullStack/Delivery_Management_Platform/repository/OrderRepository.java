package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long>
{
    // find orders by user id
    List<Order> findByUserId(Long userId);

    // find orders by status
    List<Order> findByStatus(OrderStatus status);
}
