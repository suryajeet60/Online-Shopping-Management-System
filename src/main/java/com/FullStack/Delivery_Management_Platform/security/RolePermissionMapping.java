package com.FullStack.Delivery_Management_Platform.security;

import com.FullStack.Delivery_Management_Platform.entity.type.PermissionType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;

import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class RolePermissionMapping
{
    private RolePermissionMapping()
    {
        // Prevent object creation
    }

    private static final Map<Role, Set<PermissionType>> ROLE_PERMISSIONS = new EnumMap<>(Role.class);

    static
    {
        // ================= SUPER ADMIN =================
        ROLE_PERMISSIONS.put(
                Role.SUPER_ADMIN,
                EnumSet.of(
                        PermissionType.ADMIN_ACCESS,

                        PermissionType.USER_READ,
                        PermissionType.USER_WRITE,
                        PermissionType.USER_DELETE,

                        PermissionType.SHOP_READ,
                        PermissionType.SHOP_WRITE,
                        PermissionType.SHOP_APPROVE,
                        PermissionType.SHOP_DELETE,

                        PermissionType.PRODUCT_READ,
                        PermissionType.PRODUCT_WRITE,
                        PermissionType.PRODUCT_DELETE,

                        PermissionType.ORDER_READ,
                        PermissionType.ORDER_WRITE,
                        PermissionType.ORDER_CANCEL,

                        PermissionType.PAYMENT_READ,
                        PermissionType.PAYMENT_WRITE
                )
        );

        // ================= SHOP MANAGER =================
        ROLE_PERMISSIONS.put(
                Role.SHOP_MANAGER,
                EnumSet.of(
                        PermissionType.SHOP_READ,
                        PermissionType.SHOP_WRITE,

                        PermissionType.PRODUCT_READ,
                        PermissionType.PRODUCT_WRITE,
                        PermissionType.PRODUCT_DELETE,

                        PermissionType.ORDER_READ,

                        PermissionType.PAYMENT_READ
                )
        );

        // ================= CUSTOMER =================
        ROLE_PERMISSIONS.put(
                Role.CUSTOMER,
                EnumSet.of(
                        PermissionType.PRODUCT_READ,

                        PermissionType.ORDER_READ,
                        PermissionType.ORDER_WRITE,
                        PermissionType.ORDER_CANCEL,

                        PermissionType.PAYMENT_READ,
                        PermissionType.PAYMENT_WRITE
                )
        );
    }

    //Returns all permissions assigned to the given role.

    public static Set<PermissionType> getPermissions(Role role)
    {
        return ROLE_PERMISSIONS.getOrDefault(role, Collections.emptySet());
    }

     // Checks whether a role has a specific permission.

    public static boolean hasPermission(Role role, PermissionType permission)
    {
        return getPermissions(role).contains(permission);
    }
}
