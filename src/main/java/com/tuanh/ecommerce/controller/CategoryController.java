package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.CreateCategoryRequest;
import com.tuanh.ecommerce.dto.request.UpdateCategoryRequest;
import com.tuanh.ecommerce.dto.response.CategoryResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.CategoryService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Response<Void>> createCategory(
            @Valid @RequestBody CreateCategoryRequest request) {
        categoryService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<Void>builder()
                                .code(SuccessCode.CREATE_CATEGORY_SUCCESS.getCode())
                                .message(SuccessCode.CREATE_CATEGORY_SUCCESS.getMessage())
                                .build());
    }

    @GetMapping
    public ResponseEntity<Response<List<CategoryResponse>>> getAllCategories() {
        return ResponseEntity.ok(
                Response.<List<CategoryResponse>>builder()
                        .code(SuccessCode.GET_CATEGORIES_SUCCESS.getCode())
                        .message(SuccessCode.GET_CATEGORIES_SUCCESS.getMessage())
                        .result(categoryService.getAllCategories())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<CategoryResponse>> getAllChildCategories(@PathVariable Long id) {
        return ResponseEntity.ok(
                Response.<CategoryResponse>builder()
                        .code(SuccessCode.GET_CATEGORY_SUCCESS.getCode())
                        .message(SuccessCode.GET_CATEGORY_SUCCESS.getMessage())
                        .result(categoryService.getAllChildCategories(id))
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<CategoryResponse>> updateCategory(
            @PathVariable Long id, @Valid @RequestBody UpdateCategoryRequest request) {

        return ResponseEntity.ok(
                Response.<CategoryResponse>builder()
                        .code(SuccessCode.UPDATE_CATEGORY_SUCCESS.getCode())
                        .message(SuccessCode.UPDATE_CATEGORY_SUCCESS.getMessage())
                        .result(categoryService.updateCategory(id, request))
                        .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteCategory(@PathVariable Long id) {

        categoryService.deleteCategory(id);

        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.DELETE_CATEGORY_SUCCESS.getCode())
                        .message(SuccessCode.DELETE_CATEGORY_SUCCESS.getMessage())
                        .build());
    }
}
