package com.FullStack.Delivery_Management_Platform.security;

import com.FullStack.Delivery_Management_Platform.dto.login.LoginRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.login.LoginResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.signup.SignUpRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.signup.SignUpResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    // REGISTER
    public SignUpResponseDTO register(SignUpRequestDTO request)
    {

        if (userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exists.");
        }

        if (userRepository.existsByPhoneNo(request.getPhoneNo()))
        {
            throw new RuntimeException("Phone number already exists.");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNo(request.getPhoneNo());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(
                request.getRole() == null
                        ? Role.CUSTOMER
                        : request.getRole()
        );

        user.setAuthProvider(AuthProviderType.LOCAL);

        user.setActive(true);

        User savedUser = userRepository.save(user);

        SignUpResponseDTO response = new SignUpResponseDTO();

        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setPhoneNo(savedUser.getPhoneNo());
        response.setRole(savedUser.getRole());
        response.setAuthProvider(savedUser.getAuthProvider());
        response.setActive(savedUser.isActive());
        response.setCreatedAt(savedUser.getCreatedAt());
        response.setMessage("User registered successfully.");

        return response;
    }

    // LOGIN
    public LoginResponseDTO login(LoginRequestDTO request)
    {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password."));

        if (!user.isActive())
        {
            throw new RuntimeException("User account is disabled.");
        }

        boolean passwordMatched =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatched)
        {
            throw new RuntimeException("Invalid email or password.");
        }

        // Load UserDetails
        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(user.getEmail());

        // Generate JWT Token
        String token = jwtService.generateToken(userDetails);

        LoginResponseDTO response = new LoginResponseDTO();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setToken(token);
        response.setMessage("Login successful.");

        return response;
    }
}
