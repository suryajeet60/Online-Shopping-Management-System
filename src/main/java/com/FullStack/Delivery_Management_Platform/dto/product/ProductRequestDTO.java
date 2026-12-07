package com.FullStack.Delivery_Management_Platform.dto.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO     // Used when creating or updating a product.
{
    @NotBlank(message = "Product name is required.")
    private String name;

    @NotBlank(message = "Product description is required.")
    private String description;

    @NotNull(message = "Product price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0.")
    private BigDecimal price;

    @Min(value = 0, message = "Stock cannot be negative.")
    private int stock;

    @NotBlank(message = "Product category is required.")
    private String category;

    private boolean isAvailable;

    // Instead of full Shop object, just pass ID
    @NotNull(message = "Shop ID is required.")
    private Long shopId;
}