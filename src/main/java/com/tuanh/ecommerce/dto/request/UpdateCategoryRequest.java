package com.tuanh.ecommerce.dto.request;

import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCategoryRequest {

    @NotBlank(message = "Category name must not be blank")
    private String name;

    private Long parentCategory;
}
