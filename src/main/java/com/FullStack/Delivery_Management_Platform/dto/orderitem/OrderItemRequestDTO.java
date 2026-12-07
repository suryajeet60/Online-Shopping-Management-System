package com.FullStack.Delivery_Management_Platform.dto.orderitem;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemRequestDTO
{
    @NotNull(message = "Product ID is required.")
    private Long productId;

    @Positive(message = "Quantity must be greater than 0.")
    private int quantity;
}
