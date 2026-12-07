package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.Shop;
import com.FullStack.Delivery_Management_Platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long>   //JpaRepository automatically provides built-in database operations.
{
    // Get all shops owned by a specific user
    List<Shop> findByOwner(User owner);

    // Get all approved shops
    List<Shop> findByIsApprovedTrue();

    // Get all shops that are not approved
    List<Shop> findByIsApprovedFalse();

    // Find shops by name
    List<Shop> findByNameContainingIgnoreCase(String name);
}
