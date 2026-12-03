package com.tuanh.ecommerce.service;

import com.tuanh.ecommerce.dto.request.CreateCategoryRequest;
import com.tuanh.ecommerce.dto.request.UpdateCategoryRequest;
import com.tuanh.ecommerce.dto.response.CategoryResponse;
import com.tuanh.ecommerce.entity.product.Category;
import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.mapper.CategoryMapper;
import com.tuanh.ecommerce.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @PreAuthorize("hasAuthority('ADMIN')")
    public void createCategory(CreateCategoryRequest request) {
        Category parentCategory = null;
        if (request.getParentCategory() != null) {
            parentCategory =
                    categoryRepository
                            .findById(request.getParentCategory())
                            .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));
        }
        Category category =
                Category.builder().name(request.getName()).parentCategory(parentCategory).build();
        categoryRepository.save(category);
    }

    public List<CategoryResponse> getAllCategories() {
        List<Category> list = categoryRepository.findAll();
        return categoryMapper.fromCategoryToCategoryResponseList(list);
    }

    public CategoryResponse getAllChildCategories(Long id) {
        Category parentCategory =
                categoryRepository
                        .findByIdWithChildren(id)
                        .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));
        return CategoryResponse.builder()
                .id(parentCategory.getId())
                .name(parentCategory.getName())
                .parentId(
                        parentCategory.getParentCategory() != null
                                ? parentCategory.getParentCategory().getId()
                                : null)
                .childrens(
                        parentCategory.getChildrens().stream()
                                .map(
                                        child ->
                                                CategoryResponse.builder()
                                                        .id(child.getId())
                                                        .name(child.getName())
                                                        .parentId(parentCategory.getId())
                                                        .build())
                                .toList())
                .build();
    }

    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
    public CategoryResponse updateCategory(Long id, UpdateCategoryRequest request) {

        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));

        Category parentCategory = null;

        if (request.getParentCategory() != null) {
            if (id.equals(request.getParentCategory())) {
                throw new AppException(ErrorCode.INVALID_CATEGORY_PARENT);
            }

            parentCategory =
                    categoryRepository
                            .findById(request.getParentCategory())
                            .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));
        }

        category.setName(request.getName());
        category.setParentCategory(parentCategory);

        return categoryMapper.fromCategoryToCategoryResponse(category);
    }

    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
    public void deleteCategory(Long id) {
        Category category =
                categoryRepository
                        .findById(id)
                        .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXIST));

        if (!category.getChildrens().isEmpty()) {
            throw new AppException(ErrorCode.CATEGORY_HAS_CHILDREN);
        }

        if (!category.getProducts().isEmpty()) {
            throw new AppException(ErrorCode.CATEGORY_HAS_PRODUCTS);
        }

        categoryRepository.delete(category);
    }
}
