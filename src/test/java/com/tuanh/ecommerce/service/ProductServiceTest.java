package com.tuanh.ecommerce.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.tuanh.ecommerce.dto.request.CreateProductRequest;
import com.tuanh.ecommerce.entity.product.Category;
import com.tuanh.ecommerce.entity.product.Product;
import com.tuanh.ecommerce.enums.product.ProductStatus;
import com.tuanh.ecommerce.repository.CategoryRepository;
import com.tuanh.ecommerce.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock private ProductRepository productRepository;

    @Mock private CategoryRepository categoryRepository;

    @InjectMocks private ProductService productService;

    @Test
    public void createProduct_whenQuantityIsZero_shouldSaveWithOutOfStockStatus() {
        // Given
        CreateProductRequest request =
                CreateProductRequest.builder()
                        .name("Watch")
                        .price(new BigDecimal("1200.00"))
                        .category(1L)
                        .quantity(0)
                        .build();

        when(categoryRepository.findById(request.getCategory()))
                .thenReturn(Optional.of(new Category()));
        ArgumentCaptor<Product> productArgumentCaptor = ArgumentCaptor.forClass(Product.class);

        // When
        productService.createProduct(request);

        // Then
        verify(productRepository).save(productArgumentCaptor.capture());
        assertEquals(ProductStatus.OUT_OF_STOCK, productArgumentCaptor.getValue().getStatus());
    }
}
