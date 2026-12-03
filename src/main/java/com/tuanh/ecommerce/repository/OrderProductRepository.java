package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.cart_order.OrderProduct;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {}
