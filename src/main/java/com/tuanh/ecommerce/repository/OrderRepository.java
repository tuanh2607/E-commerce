package com.tuanh.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tuanh.ecommerce.entity.cart_order.Order;
import java.util.List;
import com.tuanh.ecommerce.entity.user.User;


public interface OrderRepository extends JpaRepository<Order, Long>{
    List<Order> findByUser(User user);
}
