package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.order.OrderResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.product.ProductResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.shop.ShopResponseDTO;
import com.FullStack.Delivery_Management_Platform.dto.user.UserResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import com.FullStack.Delivery_Management_Platform.service.OrderService;
import com.FullStack.Delivery_Management_Platform.service.PaymentService;
import com.FullStack.Delivery_Management_Platform.service.ProductService;
import com.FullStack.Delivery_Management_Platform.service.ShopService;
import com.FullStack.Delivery_Management_Platform.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class AdminController
{
    private final UserService userService;
    private final ShopService shopService;
    private final ProductService productService;
    private final OrderService orderService;
    private final PaymentService paymentService;

    // ================= USER =================

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers()
    {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/users/active")
    public ResponseEntity<List<UserResponseDTO>> getActiveUsers()
    {
        return ResponseEntity.ok(userService.getActiveUsers());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully.");
    }

    // ================= SHOP =================

    @GetMapping("/shops")
    public ResponseEntity<List<ShopResponseDTO>> getAllShops()
    {
        return ResponseEntity.ok(shopService.getAllShops());
    }

    @GetMapping("/shops/pending")
    public ResponseEntity<List<ShopResponseDTO>> getPendingShops()
    {
        return ResponseEntity.ok(shopService.getPendingShops());
    }

    @PutMapping("/shops/{id}/approve")
    public ResponseEntity<ShopResponseDTO> approveShop(@PathVariable Long id)
    {
        return ResponseEntity.ok(shopService.approveShop(id));
    }

    @DeleteMapping("/shops/{id}")
    public ResponseEntity<String> deleteShop(@PathVariable Long id)
    {
        shopService.deleteShop(id);
        return ResponseEntity.ok("Shop deleted successfully.");
    }

    // ================= PRODUCT =================

    @GetMapping("/products")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts()
    {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id)
    {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully.");
    }

    // ================= ORDER =================

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders()
    {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PutMapping("/orders/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status)
    {
        return ResponseEntity.ok(
                orderService.updateOrderStatus(orderId, status)
        );
    }

    // ================= PAYMENT =================

    @GetMapping("/payments/status/{status}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByStatus(
            @PathVariable String status)
    {
        return ResponseEntity.ok(
                paymentService.getPaymentsByStatus(status)
        );
    }

    @PutMapping("/payments/{transactionId}/success")
    public ResponseEntity<PaymentResponseDTO> markPaymentSuccess(
            @PathVariable String transactionId)
    {
        return ResponseEntity.ok(
                paymentService.markPaymentSuccess(transactionId)
        );
    }

    @PutMapping("/payments/{transactionId}/failed")
    public ResponseEntity<PaymentResponseDTO> markPaymentFailed(
            @PathVariable String transactionId)
    {
        return ResponseEntity.ok(
                paymentService.markPaymentFailed(transactionId)
        );
    }

    @GetMapping("/payments")
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments()
    {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }
}
