package com.FullStack.Delivery_Management_Platform.service;

import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentResponseDTO;

import java.util.List;

public interface PaymentService
{
    PaymentResponseDTO createPayment(PaymentRequestDTO request);

    PaymentResponseDTO getPaymentById(Long id);

    PaymentResponseDTO getPaymentByTransactionId(String transactionId);

    List<PaymentResponseDTO> getPaymentsByStatus(String status);

    PaymentResponseDTO markPaymentSuccess(String transactionId);

    PaymentResponseDTO markPaymentFailed(String transactionId);

    List<PaymentResponseDTO> getAllPayments();
}
