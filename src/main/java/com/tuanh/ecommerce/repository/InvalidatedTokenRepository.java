package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.user.InvalidatedToken;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, String> {
    boolean existsById(String id);
}
