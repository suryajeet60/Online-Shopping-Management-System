package com.FullStack.Delivery_Management_Platform.security;

import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.PermissionType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUtil
{
    private final UserRepository userRepository;

    // Returns current Authentication object.
    public Authentication getAuthentication()
    {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    // Returns true if user is authenticated.
    public boolean isAuthenticated()
    {
        Authentication authentication = getAuthentication();

        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    // Returns logged-in user's email.
    public String getCurrentUserEmail()
    {
        if (!isAuthenticated())
        {
            throw new RuntimeException("No authenticated user found.");
        }

        return getAuthentication().getName();
    }

    // Returns complete User entity.
    public User getCurrentUser()
    {
        return userRepository.findByEmail(getCurrentUserEmail())
                .orElseThrow(() ->
                        new RuntimeException("Authenticated user not found."));
    }

    // Returns logged-in user id.
    public Long getCurrentUserId()
    {
        return getCurrentUser().getId();
    }

    // Returns logged-in user's role.
    public Role getCurrentUserRole()
    {
        return getCurrentUser().getRole();
    }

    // Returns true if current user has given role.
    public boolean hasRole(Role role)
    {
        return getCurrentUserRole() == role;
    }

    // Returns true if current user has given permission.
    public boolean hasPermission(PermissionType permission)
    {
        return RolePermissionMapping.hasPermission(
                getCurrentUserRole(),
                permission
        );
    }

    // Returns true if logged-in user is Super Admin.
    public boolean isSuperAdmin()
    {
        return hasRole(Role.SUPER_ADMIN);
    }

    // Returns true if logged-in user is Shop Manager.
    public boolean isShopManager()
    {
        return hasRole(Role.SHOP_MANAGER);
    }

    // Returns true if logged-in user is Customer.
    public boolean isCustomer()
    {
        return hasRole(Role.CUSTOMER);
    }
}
