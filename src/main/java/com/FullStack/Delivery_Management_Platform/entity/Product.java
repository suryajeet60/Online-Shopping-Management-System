package com.FullStack.Delivery_Management_Platform.entity;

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
@Table(
        name = "products"
)
public class Product
{
    //*******All Columns*********//

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)      //PK
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int stock;

    @Column(nullable = false, length = 100)
    private String category;

    private boolean isAvailable = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    //******Relationships**********//

    // Many products → one shop
    @ManyToOne
    @JoinColumn(name = "shop_id", nullable = false)      //FK
    private Shop shop;

    // One product → many order items
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

}
