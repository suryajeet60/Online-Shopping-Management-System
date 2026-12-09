package com.FullStack.Delivery_Management_Platform.mapper;

import com.FullStack.Delivery_Management_Platform.dto.product.ProductRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.product.ProductResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Product;
import com.FullStack.Delivery_Management_Platform.entity.Shop;

public class ProductMapper
{
    // Convert RequestDTO → Entity
    public static Product toEntity(ProductRequestDTO dto, Shop shop)
    {
        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());
        product.setAvailable(dto.isAvailable());

        // Set relationship
        product.setShop(shop);

        return product;
    }

    // Convert Entity → ResponseDTO
    public static ProductResponseDTO toDTO(Product product)
    {
        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        dto.setCategory(product.getCategory());
        dto.setAvailable(product.isAvailable());
        dto.setCreatedAt(product.getCreatedAt());

        // Flatten shop data
        if (product.getShop() != null)
        {
            dto.setShopId(product.getShop().getId());
            dto.setShopName(product.getShop().getName());
        }

        return dto;
    }
}
