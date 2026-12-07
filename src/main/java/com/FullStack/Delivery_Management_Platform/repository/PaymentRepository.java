package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.Payment;
import com.FullStack.Delivery_Management_Platform.entity.type.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long>
{
    //  Used to fetch payment using transaction id.
    Optional<Payment> findByTransactionId(String transactionId);

    //  Used to get payments based on status.
    List<Payment> findByStatus(PaymentStatus status);

    //  Used to check duplicate transactions before saving.
    boolean existsByTransactionId(String transactionId);

}
