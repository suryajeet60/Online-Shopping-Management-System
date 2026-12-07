package com.FullStack.Delivery_Management_Platform.security;

import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.PermissionType;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService
{

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
    {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with email : " + email));

        if (!user.isActive())
        {
            throw new DisabledException("User account is disabled.");
        }

        Set<GrantedAuthority> authorities = new HashSet<>();

        // Add Role
        authorities.add(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );

        // Add Permissions
        for (PermissionType permission :
                RolePermissionMapping.getPermissions(user.getRole()))
        {
            authorities.add(
                    new SimpleGrantedAuthority(permission.name())
            );
        }

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }
}
