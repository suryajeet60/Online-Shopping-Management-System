package com.FullStack.Delivery_Management_Platform.dto.order;

import com.FullStack.Delivery_Management_Platform.dto.orderitem.OrderItemRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDTO    // Used when placing an order.
{
    @NotNull(message = "User ID is required.")
    private Long userId;

    @NotBlank(message = "Delivery address is required.")
    private String deliveryAddress;

    @NotEmpty(message = "Order must contain at least one item.")
    @Valid
    private List<OrderItemRequestDTO> items;
}
