package com.FullStack.Delivery_Management_Platform.entity.type;

public enum PermissionType
{
    // User Permissions
    USER_READ,
    USER_WRITE,
    USER_DELETE,

    // Shop Permissions
    SHOP_READ,
    SHOP_WRITE,
    SHOP_APPROVE,
    SHOP_DELETE,

    // Product Permissions
    PRODUCT_READ,
    PRODUCT_WRITE,
    PRODUCT_DELETE,

    // Order Permissions
    ORDER_READ,
    ORDER_WRITE,
    ORDER_CANCEL,

    // Payment Permissions
    PAYMENT_READ,
    PAYMENT_WRITE,

    // Admin Permission
    ADMIN_ACCESS
}
