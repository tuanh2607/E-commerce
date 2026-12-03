package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.cart_order.Cart;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {}
