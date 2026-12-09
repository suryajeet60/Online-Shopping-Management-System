package com.FullStack.Delivery_Management_Platform.entity;

import com.FullStack.Delivery_Management_Platform.entity.type.PaymentMethod;
import com.FullStack.Delivery_Management_Platform.entity.type.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table (
        name = "Payment"
)
public class Payment
{
    //*******All Columns*********//

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(nullable = false, unique = true)
    private String transactionId;

    private LocalDateTime paidAt;

    //******Relationships**********//

    // One payment → one order
    @OneToOne
    @JoinColumn(name = "order_id", nullable = false)        //FK
    private Order order;
}
