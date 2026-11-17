package com.tuanh.ecommerce.controller;

import java.util.List;

import com.tuanh.ecommerce.dto.request.UpdateStockRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tuanh.ecommerce.dto.request.CreateProductRequest;
import com.tuanh.ecommerce.dto.request.ProductPatchRequest;
import com.tuanh.ecommerce.dto.response.ProductResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping 
    public ResponseEntity<Response<Void>> createProduct(@RequestBody CreateProductRequest request){
        productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Response.<Void>builder()
                                                                .message("Create product successful")
                                                                .build());
    }

    @GetMapping
    public ResponseEntity<Response<List<ProductResponse>>> getProducts(@RequestParam(required = false) String keyword, @PageableDefault(size = 2, sort = "id") Pageable pageable){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(Response.<List<ProductResponse>>builder()
                                                            .result(productService.getProducts(keyword, pageable))
                                                            .message("Get products successful")
                                                            .build()
        );
    } 
    @GetMapping("/{id}")
    public ResponseEntity<Response<ProductResponse>> getProduct(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
            Response.<ProductResponse>builder()
                        .result(productService.getProduct(id))
                        .message("Get product successful")
                        .build()
        );
    }

    @PostMapping("/{id}/stock-in")
    public ResponseEntity<Response<Void>> updateStock(@RequestBody UpdateStockRequest request, @PathVariable Long id){
        productService.updateStock(request, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                Response.<Void>builder()
                        .message("Update stock successful")
                        .build()
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Response<ProductResponse>> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductPatchRequest request) {
        return ResponseEntity.ok(
                Response.<ProductResponse>builder()
                        .result(productService.updateProduct(id, request))
                        .message("Update product successful")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> disableProduct(@PathVariable Long id) {
        productService.disableProduct(id);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .message("Disable product successful")
                        .build()
        );
    }
}
