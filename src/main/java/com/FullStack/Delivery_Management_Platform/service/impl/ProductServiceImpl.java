package com.FullStack.Delivery_Management_Platform.service.impl;

import com.FullStack.Delivery_Management_Platform.dto.product.ProductRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.product.ProductResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Product;
import com.FullStack.Delivery_Management_Platform.entity.Shop;
import com.FullStack.Delivery_Management_Platform.mapper.ProductMapper;
import com.FullStack.Delivery_Management_Platform.repository.ProductRepository;
import com.FullStack.Delivery_Management_Platform.repository.ShopRepository;
import com.FullStack.Delivery_Management_Platform.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService
{
    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;

    // CREATE PRODUCT
    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto)
    {
        // Validate shop
        Shop shop = shopRepository.findById(dto.getShopId())
                .orElseThrow(() -> new EntityNotFoundException("Shop not found"));

        // Convert DTO → Entity
        Product product = ProductMapper.toEntity(dto, shop);

        Product saved = productRepository.save(product);

        return ProductMapper.toDTO(saved);
    }

    // UPDATE PRODUCT
    @Override
    public ProductResponseDTO updateProduct(Long productId, ProductRequestDTO dto)
    {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        // Update fields
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());
        product.setAvailable(dto.isAvailable());

        // Optional: update shop if changed
        if (dto.getShopId() != null &&
                !dto.getShopId().equals(product.getShop().getId()))
        {
            Shop newShop = shopRepository.findById(dto.getShopId())
                    .orElseThrow(() -> new EntityNotFoundException("Shop not found"));
            product.setShop(newShop);
        }

        Product updated = productRepository.save(product);

        return ProductMapper.toDTO(updated);
    }

    // DELETE PRODUCT
    @Override
    public void deleteProduct(Long productId)
    {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        productRepository.delete(product);
    }

    // GET PRODUCT BY ID
    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long productId)
    {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        return ProductMapper.toDTO(product);
    }

    // GET ALL PRODUCTS
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts()
    {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    // FILTER BY CATEGORY
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByCategory(String category)
    {
        return productRepository.findByCategory(category)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    // AVAILABLE PRODUCTS
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAvailableProducts()
    {
        return productRepository.findByIsAvailableTrue()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    // PRODUCTS BY SHOP
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByShop(Long shopId)
    {
        return productRepository.findByShopId(shopId)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    // FILTER BY PRICE
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByMaxPrice(BigDecimal price)
    {
        return productRepository.findByPriceLessThanEqual(price)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }
}
