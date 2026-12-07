package com.FullStack.Delivery_Management_Platform.dto.user;

import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserResponseDTO     // Used for API RESPONSE.
{
    private Long id;
    private String name;
    private String email;
    private String phoneNo;
    private Role role;
    private boolean isActive;
    private LocalDateTime createdAt;
    private AuthProviderType authProvider;
}
