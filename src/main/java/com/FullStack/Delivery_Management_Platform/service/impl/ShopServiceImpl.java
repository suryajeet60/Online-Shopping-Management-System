package com.FullStack.Delivery_Management_Platform.service.impl;

import com.FullStack.Delivery_Management_Platform.dto.shop.ShopRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.shop.ShopResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Shop;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.mapper.ShopMapper;
import com.FullStack.Delivery_Management_Platform.repository.ShopRepository;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import com.FullStack.Delivery_Management_Platform.service.ShopService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopServiceImpl implements ShopService
{
    private final ShopRepository shopRepository;
    private final UserRepository userRepository;

    // Create Shop
    @Override
    public ShopResponseDTO createShop(ShopRequestDTO dto)
    {
        User owner = userRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new EntityNotFoundException("Owner not found"));

        Shop shop = ShopMapper.toEntity(dto, owner);

        Shop savedShop = shopRepository.save(shop);

        return ShopMapper.toDTO(savedShop);
    }

    // Get Shop by ID
    @Override
    @Transactional(readOnly = true)
    public ShopResponseDTO getShopById(Long id)
    {
        Shop shop = shopRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shop not found"));

        return ShopMapper.toDTO(shop);
    }

    // Get All Shops
    @Override
    @Transactional(readOnly = true)
    public List<ShopResponseDTO> getAllShops()
    {
        return shopRepository.findAll()
                .stream()
                .map(ShopMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Approved Shops
    @Override
    @Transactional(readOnly = true)
    public List<ShopResponseDTO> getApprovedShops()
    {
        return shopRepository.findByIsApprovedTrue()
                .stream()
                .map(ShopMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Pending Shops
    @Override
    @Transactional(readOnly = true)
    public List<ShopResponseDTO> getPendingShops()
    {
        return shopRepository.findByIsApprovedFalse()
                .stream()
                .map(ShopMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Shops by Owner
    @Override
    @Transactional(readOnly = true)       //readOnly = true => "I am only looking at the data, not changing it."
    public List<ShopResponseDTO> getShopsByOwner(Long ownerId)
    {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return shopRepository.findByOwner(owner)
                .stream()
                .map(ShopMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Search by Name
    @Override
    @Transactional(readOnly = true)
    public List<ShopResponseDTO> searchShopsByName(String name)
    {
        return shopRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(ShopMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Update Shop
    @Override
    public ShopResponseDTO updateShop(Long id, ShopRequestDTO dto)
    {
        Shop shop = shopRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shop not found"));

        shop.setName(dto.getName());
        shop.setDescription(dto.getDescription());
        shop.setAddress(dto.getAddress());

        Shop updated = shopRepository.save(shop);

        return ShopMapper.toDTO(updated);
    }

    // Delete Shop
    @Override
    public void deleteShop(Long id)
    {
        Shop shop = shopRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shop not found"));

        shopRepository.delete(shop);
    }

    // Approve Shop (ADMIN FEATURE)
    @Override
    public ShopResponseDTO approveShop(Long id)
    {
        Shop shop = shopRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shop not found"));

        shop.setApproved(true);

        return ShopMapper.toDTO(shop);
    }
}
