package com.tuanh.ecommerce.dto.request;

import jakarta.validation.constraints.PositiveOrZero;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductPatchRequest {
    private String name;

    @PositiveOrZero private BigDecimal price;

    private String description;

    private Long category;
}
