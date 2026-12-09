package com.FullStack.Delivery_Management_Platform.dto.payment;

import com.FullStack.Delivery_Management_Platform.entity.type.PaymentMethod;
import com.FullStack.Delivery_Management_Platform.entity.type.PaymentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentRequestDTO
{
    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    // Optional because your service sets PENDING by default if null
    private PaymentStatus status;

    @NotBlank(message = "Transaction ID is required")
    private String transactionId;

    @NotNull(message = "Order ID is required")
    private Long orderId;          // Important (link to Order)
}
