package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.user.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    boolean existsByUsername(String name);

    Optional<User> findByUsername(String username);
}
