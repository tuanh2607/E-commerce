package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.user.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByUsername(String name);

    Optional<User> findByUsername(String username);

    @Query(
"""
            SELECT u FROM User u
            LEFT JOIN FETCH u.cart c
            LEFT JOIN FETCH c.items i
            LEFT JOIN FETCH i.product
            WHERE u.username = :username
""")
    Optional<User> findWithCartByUsername(@Param("username") String username);
}
