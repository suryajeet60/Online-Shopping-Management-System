package com.FullStack.Delivery_Management_Platform.dto.order;

import com.FullStack.Delivery_Management_Platform.dto.orderitem.OrderItemResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO
{
    private Long orderId;

    private Long userId;

    private BigDecimal totalAmount;

    private OrderStatus status;

    private String deliveryAddress;

    private LocalDateTime createdAt;

    private List<OrderItemResponseDTO> items;
}
