package com.FullStack.Delivery_Management_Platform.dto.login;

import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginResponseDTO
{
    private Long id;

    private String name;

    private String email;

    private Role role;

    private String token;

    private String message;
}
