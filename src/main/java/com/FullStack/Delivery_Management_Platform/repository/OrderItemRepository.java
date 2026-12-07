package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.Product;

import java.util.List;
public interface OrderItemRepository extends JpaRepository<OrderItem, Long>
{
    // Get all items of a specific order
    List<OrderItem> findByOrder(Order order);

    // Get all items for a product
    List<OrderItem> findByProduct(Product product);

}
