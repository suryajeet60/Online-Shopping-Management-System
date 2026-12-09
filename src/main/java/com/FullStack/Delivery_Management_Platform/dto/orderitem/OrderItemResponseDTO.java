package com.FullStack.Delivery_Management_Platform.dto.orderitem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponseDTO    // What user sees in response.
{
    private Long productId;
    private String productName;
    private int quantity;
    private BigDecimal price;
}
