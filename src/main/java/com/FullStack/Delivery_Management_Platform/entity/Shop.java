package com.FullStack.Delivery_Management_Platform.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table (
        name = "shops"
)

public class Shop
{
    //*******All Columns*********//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, length = 255)
    private String address;

    private boolean isApproved = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    //******Relationships*********//

    //Many shops → one owner
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)  //Foreign Key
    private User owner;

    // One shop → many products
    @OneToMany(mappedBy = "shop", cascade = CascadeType.ALL)
    private List<Product> products;

}
