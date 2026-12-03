package com.tuanh.ecommerce.service;

import com.tuanh.ecommerce.dto.request.CreateProductRequest;
import com.tuanh.ecommerce.dto.request.ProductPatchRequest;
import com.tuanh.ecommerce.dto.request.UpdateStockRequest;
import com.tuanh.ecommerce.dto.response.ProductResponse;
import com.tuanh.ecommerce.entity.product.Category;
import com.tuanh.ecommerce.entity.product.Product;
import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.enums.product.ProductStatus;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.mapper.ProductMapper;
import com.tuanh.ecommerce.repository.CategoryRepository;
import com.tuanh.ecommerce.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @PreAuthorize("hasAuthority('ADMIN')")
    public void createProduct(CreateProductRequest request) {
        Category category =
                categoryRepository
                        .findById(request.getCategory())
                        .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));

        Product product =
                Product.builder()
                        .name(request.getName())
                        .description(request.getDescription())
                        .price(request.getPrice())
                        .quantity(request.getQuantity())
                        .category(category)
                        // .status((request.getQuantity() == 0) ? ProductStatus.OUT_OF_STOCK :
                        // ProductStatus.ACTIVE)
                        .build();
        syncProductStatus(product);
        productRepository.save(product);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @Transactional
    public void updateStock(UpdateStockRequest request, Long id) {
        Product product =
                productRepository
                        .findById(id)
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));

        if (product.isDeleted()) {
            throw new AppException(ErrorCode.PRODUCT_NOT_EXIST);
        }

        int newQuantity = product.getQuantity() + request.getQuantity();

        if (newQuantity < 0) {
            throw new AppException(ErrorCode.ERROR_UPDATE_STOCK);
        }

        product.setQuantity(newQuantity);

        if (newQuantity == 0) {
            product.setStatus(ProductStatus.OUT_OF_STOCK);
        } else if (product.getStatus() == ProductStatus.OUT_OF_STOCK) {
            product.setStatus(ProductStatus.ACTIVE);
        }

        productRepository.save(product);
    }

    public List<ProductResponse> getProducts(String keyword, Pageable pageable) {
        List<Product> products =
                ((keyword == null) || (keyword.isBlank()))
                        ? productRepository.findByDeletedFalse(pageable).getContent()
                        : productRepository
                                .findByNameContainingIgnoreCaseAndDeletedFalse(keyword, pageable)
                                .getContent();
        return productMapper.fromListProductToListProductResponse(products);
    }

    public ProductResponse getProduct(Long id) {
        Product product =
                productRepository
                        .findByIdWithDetails(id)
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));
        return productMapper.fromProductToProductResponse(product);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @Transactional
    public void disableProduct(Long id) {
        Product product =
                productRepository
                        .findById(id)
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));
        product.setDeleted(true);
        product.setStatus(ProductStatus.INACTIVE);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @Transactional
    public ProductResponse updateProduct(Long id, ProductPatchRequest request) {
        Product product =
                productRepository
                        .findById(id)
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));
        if (product.isDeleted()) {
            throw new AppException(ErrorCode.PRODUCT_NOT_EXIST);
        }
        if (request.getName() != null) {
            product.setName(request.getName());
        }

        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }

        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }

        if (request.getCategory() != null) {
            Category category =
                    categoryRepository
                            .findById(request.getCategory())
                            .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));
            product.setCategory(category);
        }
        return productMapper.fromProductToProductResponse(product);
    }

    private void syncProductStatus(Product product) {
        if (product.isDeleted()) {
            product.setStatus(ProductStatus.INACTIVE);
        } else if (product.getQuantity() == 0) {
            product.setStatus(ProductStatus.OUT_OF_STOCK);
        } else {
            product.setStatus(ProductStatus.ACTIVE);
        }
    }
}
