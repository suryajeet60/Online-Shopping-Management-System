package com.FullStack.Delivery_Management_Platform.service;

import com.FullStack.Delivery_Management_Platform.dto.product.ProductRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.product.ProductResponseDTO;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService
{
    ProductResponseDTO createProduct(ProductRequestDTO dto);

    ProductResponseDTO updateProduct(Long productId, ProductRequestDTO dto);

    void deleteProduct(Long productId);

    ProductResponseDTO getProductById(Long productId);

    List<ProductResponseDTO> getAllProducts();

    List<ProductResponseDTO> getProductsByCategory(String category);

    List<ProductResponseDTO> getAvailableProducts();

    List<ProductResponseDTO> getProductsByShop(Long shopId);

    List<ProductResponseDTO> getProductsByMaxPrice(BigDecimal price);
}
