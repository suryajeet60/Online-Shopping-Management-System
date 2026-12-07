package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.payment.PaymentResponseDTO;
import com.FullStack.Delivery_Management_Platform.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController
{
    private final PaymentService paymentService;

    // Create Payment
    @PostMapping
    public ResponseEntity<PaymentResponseDTO> createPayment(
            @Valid @RequestBody PaymentRequestDTO request)
    {
        PaymentResponseDTO response = paymentService.createPayment(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get Payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(
            @PathVariable Long id)
    {
        PaymentResponseDTO response = paymentService.getPaymentById(id);
        return ResponseEntity.ok(response);
    }

    // Get Payment by Transaction ID
    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<PaymentResponseDTO> getPaymentByTransactionId(
            @PathVariable String transactionId)
    {
        PaymentResponseDTO response =
                paymentService.getPaymentByTransactionId(transactionId);

        return ResponseEntity.ok(response);
    }

    // Get Payments by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByStatus(
            @PathVariable String status)
    {
        List<PaymentResponseDTO> response =
                paymentService.getPaymentsByStatus(status);

        return ResponseEntity.ok(response);
    }

    // Mark Payment Success
    @PutMapping("/success/{transactionId}")
    public ResponseEntity<PaymentResponseDTO> markPaymentSuccess(
            @PathVariable String transactionId)
    {
        PaymentResponseDTO response =
                paymentService.markPaymentSuccess(transactionId);

        return ResponseEntity.ok(response);
    }

    // Mark Payment Failed
    @PutMapping("/failed/{transactionId}")
    public ResponseEntity<PaymentResponseDTO> markPaymentFailed(
            @PathVariable String transactionId)
    {
        PaymentResponseDTO response =
                paymentService.markPaymentFailed(transactionId);

        return ResponseEntity.ok(response);
    }
}
