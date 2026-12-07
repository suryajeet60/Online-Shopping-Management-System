package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>
{
    // find products by category
    List<Product> findByCategory(String category);

    // find available products
    List<Product> findByIsAvailableTrue();

    // find products by shop id
    List<Product> findByShopId(Long shopId);

    // find products with price less than
    List<Product> findByPriceLessThanEqual(java.math.BigDecimal price);

}
