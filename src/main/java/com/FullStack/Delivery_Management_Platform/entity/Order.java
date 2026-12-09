package com.FullStack.Delivery_Management_Platform.entity;

import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table (
       name = "orders"
)
public class Order
{
    //*******All Columns*********//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;      //PK

    @Column(nullable = false, precision = 10, scale = 2)      //eg- 10digit.2digit
    private BigDecimal total_Amount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(nullable = false, length = 255)
    private String delivery_Address;

    @CreationTimestamp
    private LocalDateTime createdAt;

    //******Relationships**********//

    // Many orders → one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)   //FK
    private User user;

    // One order → many items
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    // One order → one payment
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

}
