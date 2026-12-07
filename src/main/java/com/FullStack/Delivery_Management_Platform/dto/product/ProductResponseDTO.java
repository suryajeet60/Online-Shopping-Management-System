package com.FullStack.Delivery_Management_Platform.dto.product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO  // Used when sending product data to frontend.
{
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stock;
    private String category;
    private boolean isAvailable;
    private LocalDateTime createdAt;

    // Flattened relationship (beginner-friendly)
    private Long shopId;
    private String shopName;
}
