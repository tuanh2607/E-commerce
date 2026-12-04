package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.cart_order.Cart;
import com.tuanh.ecommerce.entity.cart_order.CartProduct;
import com.tuanh.ecommerce.entity.product.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CartProductRepository extends JpaRepository<CartProduct, Long> {
    Optional<CartProduct> findByCartAndProduct(Cart cart, Product product);

    @Modifying(clearAutomatically = true)
    @Query(
            """
              DELETE FROM CartProduct cp
              WHERE cp.cart.id = :cartId
 """)
    void deleteAllByCartId(@Param("cartId") Long cartId);
}
