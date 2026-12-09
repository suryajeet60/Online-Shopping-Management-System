package com.FullStack.Delivery_Management_Platform.mapper;

import com.FullStack.Delivery_Management_Platform.dto.user.UserRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.user.UserResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;

public class UserMapper
{

    // Convert RequestDTO → Entity
    public static User toEntity(UserRequestDTO dto)
    {
        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhoneNo(dto.getPhoneNo());
        user.setRole(dto.getRole());

        // Set Authentication Provider
        if (dto.getAuthProvider() != null)
        {
            user.setAuthProvider(dto.getAuthProvider());
        }
        else
        {
            user.setAuthProvider(AuthProviderType.LOCAL);
        }

        return user;
    }

    // Convert Entity → ResponseDTO
    public static UserResponseDTO toDTO(User user)
    {
        UserResponseDTO dto = new UserResponseDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNo(user.getPhoneNo());
        dto.setRole(user.getRole());
        dto.setAuthProvider(user.getAuthProvider());
        dto.setActive(user.isActive());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }
}
