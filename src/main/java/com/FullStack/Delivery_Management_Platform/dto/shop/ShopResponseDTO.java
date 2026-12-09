package com.FullStack.Delivery_Management_Platform.dto.shop;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShopResponseDTO     // Used when sending shop data to frontend.
{
    private Long id;
    private String name;
    private String description;
    private String address;
    private boolean isApproved;
    private LocalDateTime createdAt;

    // Instead of full User object → safe & clean
    private Long ownerId;
    private String ownerName;
}
