package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.cart_order.Order;
import com.tuanh.ecommerce.enums.oder.OrderStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query(
"""
    SELECT DISTINCT o
    FROM Order o
    JOIN o.user u
    LEFT JOIN FETCH o.orderProducts op
    LEFT JOIN FETCH op.product
    WHERE u.username = :username
    ORDER BY o.createdAt DESC
""")
    List<Order> findAllByUsername(@Param("username") String username);

    Optional<Order> findByIdAndUser_Username(Long id, String username);

    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
}
