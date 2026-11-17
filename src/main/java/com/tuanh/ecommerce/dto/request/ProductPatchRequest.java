package com.tuanh.ecommerce.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductPatchRequest {
    private String name;
    private BigDecimal price;
}
