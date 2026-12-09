package com.FullStack.Delivery_Management_Platform.repository;

import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;  // user may exist  OR   user may not exist

public interface UserRepository extends JpaRepository<User, Long>
{
    // find user by email (used for login)
    Optional<User> findByEmail(String email);

    // check if email already exists
    boolean existsByEmail(String email);

    // check if phone number exists
    boolean existsByPhoneNo(String phoneNo);

    // find users by role
    List<User> findByRole(Role role);

    // find active users
    List<User> findByIsActiveTrue();
}
