package com.FullStack.Delivery_Management_Platform.service;

import com.FullStack.Delivery_Management_Platform.dto.shop.ShopRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.shop.ShopResponseDTO;

import java.util.List;

public interface ShopService
{
    ShopResponseDTO createShop(ShopRequestDTO dto);

    ShopResponseDTO getShopById(Long id);

    List<ShopResponseDTO> getAllShops();

    List<ShopResponseDTO> getApprovedShops();

    List<ShopResponseDTO> getPendingShops();

    List<ShopResponseDTO> getShopsByOwner(Long ownerId);

    List<ShopResponseDTO> searchShopsByName(String name);

    ShopResponseDTO updateShop(Long id, ShopRequestDTO dto);

    void deleteShop(Long id);

    ShopResponseDTO approveShop(Long id);

}
