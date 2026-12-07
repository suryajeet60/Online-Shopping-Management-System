package com.FullStack.Delivery_Management_Platform.service.impl;

import com.FullStack.Delivery_Management_Platform.dto.user.UserRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.user.UserResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;
import com.FullStack.Delivery_Management_Platform.mapper.UserMapper;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import com.FullStack.Delivery_Management_Platform.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // CREATE USER
    @Override
    public UserResponseDTO createUser(UserRequestDTO requestDTO)
    {
        // Email validation
        if (userRepository.existsByEmail(requestDTO.getEmail()))
        {
            throw new RuntimeException("Email already exists!");
        }

        // Phone validation
        if (userRepository.existsByPhoneNo(requestDTO.getPhoneNo()))
        {
            throw new RuntimeException("Phone number already exists!");
        }

        User user = UserMapper.toEntity(requestDTO);

        // Set default authentication provider
        if (user.getAuthProvider() == null)
        {
            user.setAuthProvider(AuthProviderType.LOCAL);
        }

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

        User savedUser = userRepository.save(user);

        return UserMapper.toDTO(savedUser);
    }

    // GET USER BY ID
    @Override
    public UserResponseDTO getUserById(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        return UserMapper.toDTO(user);
    }

    // GET ALL USERS
    @Override
    public List<UserResponseDTO> getAllUsers()
    {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    // UPDATE USER
    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO)
    {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        // Email uniqueness check (only if changed)
        if (!existingUser.getEmail().equals(requestDTO.getEmail())
                && userRepository.existsByEmail(requestDTO.getEmail()))
        {
            throw new RuntimeException("Email already exists!");
        }

        // Phone uniqueness check (only if changed)
        if (!existingUser.getPhoneNo().equals(requestDTO.getPhoneNo())
                && userRepository.existsByPhoneNo(requestDTO.getPhoneNo()))
        {
            throw new RuntimeException("Phone number already exists!");
        }

        // Update fields
        existingUser.setName(requestDTO.getName());
        existingUser.setEmail(requestDTO.getEmail());
        existingUser.setPassword(passwordEncoder.encode(requestDTO.getPassword()));    // Encrypt updated password
        existingUser.setPhoneNo(requestDTO.getPhoneNo());
        existingUser.setRole(requestDTO.getRole());

        // Update authentication provider
        if (requestDTO.getAuthProvider() != null)
        {
            existingUser.setAuthProvider(requestDTO.getAuthProvider());
        }

        User updatedUser = userRepository.save(existingUser);

        return UserMapper.toDTO(updatedUser);
    }

    // DELETE USER (SOFT DELETE)
    @Override
    public void deleteUser(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found with id: " + id));

        user.setActive(false);   // soft delete
        userRepository.save(user);
    }

    // GET ACTIVE USERS
    @Override
    public List<UserResponseDTO> getActiveUsers()
    {
        return userRepository.findByIsActiveTrue()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }
}
