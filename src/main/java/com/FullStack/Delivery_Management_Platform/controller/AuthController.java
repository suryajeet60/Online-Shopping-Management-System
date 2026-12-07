package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.login.LoginRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.login.LoginResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.signup.SignUpRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.signup.SignUpResponseDTO;
import com.FullStack.Delivery_Management_Platform.security.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController
{

    private final AuthService authService;

    // REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<SignUpResponseDTO> register(
            @Valid @RequestBody SignUpRequestDTO request)
    {

        SignUpResponseDTO response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request)
    {

        LoginResponseDTO response = authService.login(request);

        return ResponseEntity.ok(response);
    }

}
