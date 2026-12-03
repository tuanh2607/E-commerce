package com.tuanh.ecommerce.dto.response;

import com.tuanh.ecommerce.enums.product.ProductStatus;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private List<ImageResponse> images;
    private ProductStatus status;
    private Long categoryId;
}
