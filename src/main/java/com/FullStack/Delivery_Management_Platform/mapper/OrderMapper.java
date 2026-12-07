package com.FullStack.Delivery_Management_Platform.mapper;

import com.FullStack.Delivery_Management_Platform.dto.order.OrderRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.order.OrderResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.orderitem.OrderItemResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.OrderItem;
import com.FullStack.Delivery_Management_Platform.entity.Product;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class OrderMapper    // 1] DTO → Entity ; 2] Entity → DTO (response) ; 3] OrderItems mapping.
{
    // DTO → ENTITY (CREATE ORDER)
    public static Order toEntity(OrderRequestDTO dto, User user, List<Product> products)
    {
        Order order = new Order();

        order.setUser(user);
        order.setDelivery_Address(dto.getDeliveryAddress());
        order.setStatus(OrderStatus.PLACED);

        // Convert OrderItems
        List<OrderItem> items = dto.getItems().stream().map(itemDTO -> {

            Product product = products.stream()
                    .filter(p -> p.getId().equals(itemDTO.getProductId()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());

            // price snapshot
            item.setPrice(product.getPrice());

            return item;

        }).collect(Collectors.toList());

        order.setItems(items);

        // Calculate total amount
        BigDecimal total = items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotal_Amount(total);

        return order;
    }

    // ENTITY → RESPONSE DTO
    public static OrderResponseDTO toDTO(Order order)
    {

        OrderResponseDTO dto = new OrderResponseDTO();

        dto.setOrderId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setTotalAmount(order.getTotal_Amount());
        dto.setStatus(order.getStatus());
        dto.setDeliveryAddress(order.getDelivery_Address());
        dto.setCreatedAt(order.getCreatedAt());

        // Convert items
        List<OrderItemResponseDTO> itemDTOs = order.getItems().stream().map(item -> {

            OrderItemResponseDTO itemDTO = new OrderItemResponseDTO();

            itemDTO.setProductId(item.getProduct().getId());
            itemDTO.setProductName(item.getProduct().getName());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setPrice(item.getPrice());

            return itemDTO;

        }).collect(Collectors.toList());

        dto.setItems(itemDTOs);

        return dto;
    }
}
