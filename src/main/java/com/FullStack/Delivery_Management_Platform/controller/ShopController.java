package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.shop.ShopRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.shop.ShopResponseDTO;
import com.FullStack.Delivery_Management_Platform.service.ShopService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shops")
@RequiredArgsConstructor
public class ShopController
{
    private final ShopService shopService;

    // Create Shop
    @PostMapping
    public ResponseEntity<ShopResponseDTO> createShop(@Valid @RequestBody ShopRequestDTO dto)
    {
        ShopResponseDTO createdShop = shopService.createShop(dto);
        return new ResponseEntity<>(createdShop, HttpStatus.CREATED);
    }

    // Get Shop by ID
    @GetMapping("/{id}")
    public ResponseEntity<ShopResponseDTO> getShopById(@PathVariable Long id)
    {
        return ResponseEntity.ok(shopService.getShopById(id));
    }

    // Get All Shops
    @GetMapping
    public ResponseEntity<List<ShopResponseDTO>> getAllShops()
    {
        return ResponseEntity.ok(shopService.getAllShops());
    }

    // Get Approved Shops
    @GetMapping("/approved")
    public ResponseEntity<List<ShopResponseDTO>> getApprovedShops()
    {
        return ResponseEntity.ok(shopService.getApprovedShops());
    }

    // Get Pending Shops
    @GetMapping("/pending")
    public ResponseEntity<List<ShopResponseDTO>> getPendingShops()
    {
        return ResponseEntity.ok(shopService.getPendingShops());
    }

    // Get Shops by Owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ShopResponseDTO>> getShopsByOwner(@PathVariable Long ownerId)
    {
        return ResponseEntity.ok(shopService.getShopsByOwner(ownerId));
    }

    // Search Shops by Name
    @GetMapping("/search")
    public ResponseEntity<List<ShopResponseDTO>> searchShopsByName(@RequestParam String name)
    {
        return ResponseEntity.ok(shopService.searchShopsByName(name));
    }

    // Update Shop
    @PutMapping("/{id}")
    public ResponseEntity<ShopResponseDTO> updateShop(
            @PathVariable Long id,
            @Valid @RequestBody ShopRequestDTO dto)
    {
        return ResponseEntity.ok(shopService.updateShop(id, dto));
    }

    // Delete Shop
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteShop(@PathVariable Long id)
    {
        shopService.deleteShop(id);
        return ResponseEntity.ok("Shop deleted successfully.");
    }

    // Approve Shop (Admin Feature)
    @PatchMapping("/{id}/approve")
    public ResponseEntity<ShopResponseDTO> approveShop(@PathVariable Long id)
    {
        return ResponseEntity.ok(shopService.approveShop(id));
    }
}
