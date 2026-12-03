package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.CreateProductRequest;
import com.tuanh.ecommerce.dto.request.ProductPatchRequest;
import com.tuanh.ecommerce.dto.request.UpdateStockRequest;
import com.tuanh.ecommerce.dto.response.ProductResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.ProductService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Response<Void>> createProduct(
            @Valid @RequestBody CreateProductRequest request) {
        productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<Void>builder()
                                .code(SuccessCode.CREATE_PRODUCT_SUCCESS.getCode())
                                .message(SuccessCode.CREATE_PRODUCT_SUCCESS.getMessage())
                                .build());
    }

    @GetMapping
    public ResponseEntity<Response<List<ProductResponse>>> getProducts(
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 2, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(
                Response.<List<ProductResponse>>builder()
                        .code(SuccessCode.GET_PRODUCTS_SUCCESS.getCode())
                        .result(productService.getProducts(keyword, pageable))
                        .message(SuccessCode.GET_PRODUCTS_SUCCESS.getMessage())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<ProductResponse>> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(
                Response.<ProductResponse>builder()
                        .code(SuccessCode.GET_PRODUCT_SUCCESS.getCode())
                        .result(productService.getProduct(id))
                        .message(SuccessCode.GET_PRODUCT_SUCCESS.getMessage())
                        .build());
    }

    @PostMapping("/{id}/stock-in")
    public ResponseEntity<Response<Void>> updateStock(
            @Valid @RequestBody UpdateStockRequest request, @PathVariable Long id) {
        productService.updateStock(request, id);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.UPDATE_STOCK_SUCCESS.getCode())
                        .message(SuccessCode.UPDATE_STOCK_SUCCESS.getMessage())
                        .build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Response<ProductResponse>> updateProduct(
            @PathVariable Long id, @Valid @RequestBody ProductPatchRequest request) {
        return ResponseEntity.ok(
                Response.<ProductResponse>builder()
                        .code(SuccessCode.UPDATE_PRODUCT_SUCCESS.getCode())
                        .result(productService.updateProduct(id, request))
                        .message(SuccessCode.UPDATE_PRODUCT_SUCCESS.getMessage())
                        .build());
    }

    /**
     * Soft delete, It's just marked true by a boolean parameter, the real record is existed in
     * database
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> disableProduct(@PathVariable Long id) {
        productService.disableProduct(id);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.DISABLE_PRODUCT_SUCCESS.getCode())
                        .message(SuccessCode.DISABLE_PRODUCT_SUCCESS.getMessage())
                        .build());
    }
}
