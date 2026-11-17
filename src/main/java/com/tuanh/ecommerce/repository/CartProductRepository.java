package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.cart_order.Cart;
import com.tuanh.ecommerce.entity.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import com.tuanh.ecommerce.entity.cart_order.CartProduct;

import java.util.Optional;

public interface CartProductRepository extends JpaRepository<CartProduct, Long>{
    Optional<CartProduct> findByCartAndProduct(Cart cart, Product product);
}
