package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.payment.Payment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {}
