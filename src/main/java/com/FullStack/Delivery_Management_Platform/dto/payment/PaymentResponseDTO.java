package com.FullStack.Delivery_Management_Platform.dto.payment;

import com.FullStack.Delivery_Management_Platform.entity.type.PaymentMethod;
import com.FullStack.Delivery_Management_Platform.entity.type.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentResponseDTO
{
    private Long id;

    private PaymentMethod paymentMethod;

    private PaymentStatus status;

    private String transactionId;

    private LocalDateTime paidAt;

    private Long orderId;   // Keep it simple (no full Order object)
}
