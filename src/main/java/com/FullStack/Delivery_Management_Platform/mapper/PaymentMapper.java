package com.FullStack.Delivery_Management_Platform.mapper;

import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.Payment;

public class PaymentMapper
{
    // Convert RequestDTO → Entity
    public static Payment toEntity(PaymentRequestDTO dto, Order order)
    {
        Payment payment = new Payment();

        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setStatus(dto.getStatus());
        payment.setTransactionId(dto.getTransactionId());
        payment.setOrder(order);

        return payment;
    }

    // Convert Entity → ResponseDTO
    public static PaymentResponseDTO toDTO(Payment payment)
    {
        PaymentResponseDTO dto = new PaymentResponseDTO();

        dto.setId(payment.getId());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setStatus(payment.getStatus());
        dto.setTransactionId(payment.getTransactionId());
        dto.setPaidAt(payment.getPaidAt());

        if (payment.getOrder() != null)
        {
            dto.setOrderId(payment.getOrder().getId());
        }

        return dto;
    }
}
