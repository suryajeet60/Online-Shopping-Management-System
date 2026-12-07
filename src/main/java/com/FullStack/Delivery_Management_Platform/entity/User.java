package com.FullStack.Delivery_Management_Platform.entity;

import com.FullStack.Delivery_Management_Platform.entity.type.AuthProviderType;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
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
        name = "users"
)

public class User
{

    //*******All Columns*********//
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 150, unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String phoneNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthProviderType authProvider = AuthProviderType.LOCAL;

    @Column(nullable = false)
    private boolean isActive = true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    //******Relationships**********//

    // One user → many Shops
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Shop> shops;

    // One user → many orders
    @OneToMany(mappedBy = "user")
    private List<Order> orders;
}
