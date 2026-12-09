package com.FullStack.Delivery_Management_Platform.service;

import com.FullStack.Delivery_Management_Platform.dto.user.UserRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.user.UserResponseDTO;

import java.util.List;

public interface UserService
{
    UserResponseDTO createUser(UserRequestDTO requestDTO);

    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO);

    void deleteUser(Long id);

    List<UserResponseDTO> getActiveUsers();
}
