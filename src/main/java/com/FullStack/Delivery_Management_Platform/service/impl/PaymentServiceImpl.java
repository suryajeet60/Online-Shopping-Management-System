package com.FullStack.Delivery_Management_Platform.service.impl;

import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.Payment;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import com.FullStack.Delivery_Management_Platform.entity.type.PaymentStatus;
import com.FullStack.Delivery_Management_Platform.mapper.PaymentMapper;
import com.FullStack.Delivery_Management_Platform.repository.OrderRepository;
import com.FullStack.Delivery_Management_Platform.repository.PaymentRepository;
import com.FullStack.Delivery_Management_Platform.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService
{
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    // CREATE PAYMENT
    @Override
    @Transactional
    public PaymentResponseDTO createPayment(PaymentRequestDTO request)
    {
        // 1. Validate Order
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // 2. Prevent payment for cancelled/delivered orders
        if (order.getStatus() == OrderStatus.CANCELLED ||
                order.getStatus() == OrderStatus.DELIVERED)
        {
            throw new RuntimeException("Payment not allowed for this order status");
        }

        // 3. Prevent duplicate transaction
        if (paymentRepository.existsByTransactionId(request.getTransactionId()))
        {
            throw new RuntimeException("Duplicate transaction ID");
        }

        // 4. Prevent multiple payments (since 1:1 mapping)
        if (order.getPayment() != null)
        {
            throw new RuntimeException("Payment already exists for this order");
        }

        // 5. Create Payment
        Payment payment = PaymentMapper.toEntity(request, order);

        // Default status if not provided
        if (payment.getStatus() == null)
        {
            payment.setStatus(PaymentStatus.PENDING);
        }

        Payment saved = paymentRepository.save(payment);

        return PaymentMapper.toDTO(saved);
    }

    // GET BY ID
    @Override
    public PaymentResponseDTO getPaymentById(Long id)
    {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        return PaymentMapper.toDTO(payment);
    }

    // GET BY TRANSACTION ID
    @Override
    public PaymentResponseDTO getPaymentByTransactionId(String transactionId)
    {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        return PaymentMapper.toDTO(payment);
    }

    // GET BY STATUS
    @Override
    public List<PaymentResponseDTO> getPaymentsByStatus(String status)
    {
        PaymentStatus paymentStatus;

        try
        {
            paymentStatus = PaymentStatus.valueOf(status.toUpperCase());
        }
        catch (Exception e)
        {
            throw new RuntimeException("Invalid payment status");
        }

        return paymentRepository.findByStatus(paymentStatus)
                .stream()
                .map(PaymentMapper::toDTO)
                .collect(Collectors.toList());
    }

    // MARK SUCCESS
    @Override
    @Transactional
    public PaymentResponseDTO markPaymentSuccess(String transactionId)
    {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS)
        {
            return PaymentMapper.toDTO(payment); // idempotent
        }

        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setPaidAt(LocalDateTime.now());

        // Update order status
        Order order = payment.getOrder();
        order.setStatus(OrderStatus.CONFIRMED);

        return PaymentMapper.toDTO(payment);
    }

    // MARK FAILED
    @Override
    @Transactional
    public PaymentResponseDTO markPaymentFailed(String transactionId)
    {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.FAILED)
        {
            return PaymentMapper.toDTO(payment); // idempotent
        }

        payment.setStatus(PaymentStatus.FAILED);

        return PaymentMapper.toDTO(payment);
    }

    @Override
    public List<PaymentResponseDTO> getAllPayments()
    {
        return paymentRepository.findAll()
                .stream()
                .map(PaymentMapper::toDTO)
                .toList();
    }
}
