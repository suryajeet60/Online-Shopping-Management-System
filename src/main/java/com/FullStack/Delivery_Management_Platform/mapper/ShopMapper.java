package com.FullStack.Delivery_Management_Platform.mapper;

import com.FullStack.Delivery_Management_Platform.dto.shop.ShopRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.shop.ShopResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Shop;
import com.FullStack.Delivery_Management_Platform.entity.User;

public class ShopMapper
{
    // Convert RequestDTO → Entity
    public static Shop toEntity(ShopRequestDTO dto, User owner)
    {
        Shop shop = new Shop();

        shop.setName(dto.getName());
        shop.setDescription(dto.getDescription());
        shop.setAddress(dto.getAddress());
        shop.setOwner(owner);

        return shop;
    }

    // Convert Entity → ResponseDTO
    public static ShopResponseDTO toDTO(Shop shop)
    {
        ShopResponseDTO dto = new ShopResponseDTO();

        dto.setId(shop.getId());
        dto.setName(shop.getName());
        dto.setDescription(shop.getDescription());
        dto.setAddress(shop.getAddress());
        dto.setApproved(shop.isApproved());
        dto.setCreatedAt(shop.getCreatedAt());

        // Flatten owner
        if (shop.getOwner() != null)
        {
            dto.setOwnerId(shop.getOwner().getId());
            dto.setOwnerName(shop.getOwner().getName());
        }

        return dto;
    }
}
