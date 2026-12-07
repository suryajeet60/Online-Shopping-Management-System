package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.order.OrderRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.order.OrderResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import com.FullStack.Delivery_Management_Platform.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController
{
    private final OrderService orderService;

    // PLACE ORDER
    // POST: /orders
    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @Valid @RequestBody OrderRequestDTO request)
    {
        OrderResponseDTO response = orderService.placeOrder(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL ORDERS OF A USER
    // GET: /orders/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByUser(
            @PathVariable Long userId)
    {
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }

    // GET ALL ORDERS (ADMIN)
    // GET: /orders
    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders()
    {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // UPDATE ORDER STATUS
    // PUT: /orders/{orderId}/status
    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status)
    {
        return ResponseEntity.ok(
                orderService.updateOrderStatus(orderId, status)
        );
    }

    // CANCEL ORDER
    // PUT: /orders/{orderId}/cancel
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<String> cancelOrder(
            @PathVariable Long orderId)
    {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok("Order cancelled successfully.");
    }
}
