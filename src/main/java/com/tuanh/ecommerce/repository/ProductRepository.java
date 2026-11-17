package com.tuanh.ecommerce.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tuanh.ecommerce.entity.product.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>{
    Page<Product> findByDeletedFalse(Pageable pageable);

    Page<Product> findByNameContainingIgnoreCaseAndDeletedFalse(String name, Pageable pageable);

    @Query("SELECT p FROM Product AS p LEFT JOIN FETCH p.images LEFT JOIN FETCH p.category " +
            "WHERE p.id = :id AND p.deleted = false")
    Product findByIdWithDetails(@Param("id") Long id);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id IN :ids")
    List<Product> findAllByIdInWithLock(@Param("ids") List<Long> ids);
}
