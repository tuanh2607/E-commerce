package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.enums.oder.OrderStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.tuanh.ecommerce.entity.cart_order.Order;


import java.util.List;
import java.util.Optional;

import com.tuanh.ecommerce.entity.user.User;


public interface OrderRepository extends JpaRepository<Order, Long>{
    List<Order> findByUser(User user);
    Optional<Order> findByIdAndUser_Username(Long id, String username);

    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
}
