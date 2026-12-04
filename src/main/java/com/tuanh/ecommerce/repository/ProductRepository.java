package com.tuanh.ecommerce.repository;

import com.tuanh.ecommerce.entity.product.Product;

import jakarta.persistence.LockModeType;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByDeletedFalse(Pageable pageable);

    Page<Product> findByNameContainingIgnoreCaseAndDeletedFalse(String name, Pageable pageable);

    @Query(
            """
           SELECT p FROM Product p
           LEFT JOIN FETCH p.images
           LEFT JOIN FETCH p.category
           WHERE p.id = :id AND p.deleted = false
          """)
    Optional<Product> findByIdWithDetails(@Param("id") Long id);

    /**
     * ORDER BY p.id ASC force the database to lock rows in order from the smallest ID to the
     * largest ID: combine with sorted input list of id to avoid deadlock
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(
"""
            SELECT p FROM Product p
            WHERE p.id IN :ids
            ORDER BY p.id ASC
""")
    List<Product> findAllByIdInWithLock(@Param("ids") List<Long> ids);
}
