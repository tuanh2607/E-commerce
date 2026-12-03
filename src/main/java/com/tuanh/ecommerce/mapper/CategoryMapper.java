package com.tuanh.ecommerce.mapper;

import com.tuanh.ecommerce.dto.response.CategoryResponse;
import com.tuanh.ecommerce.entity.product.Category;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(source = "parentCategory.id", target = "parentId")
    CategoryResponse fromCategoryToCategoryResponse(Category category);

    List<CategoryResponse> fromCategoryToCategoryResponseList(List<Category> list);
}
