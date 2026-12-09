package com.FullStack.Delivery_Management_Platform.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "order_items"
)
public class OrderItem
{
    //*******All Columns*********//

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)        //PK
    private Long id;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    //******Relationships**********//

    // Many items → one order
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)         //FK
    private Order order;

    // Many items → one product
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)           //FK
    private Product product;

}
