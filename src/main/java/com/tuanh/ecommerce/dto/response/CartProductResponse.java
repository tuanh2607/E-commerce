package com.tuanh.ecommerce.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class CartProductResponse {
    private ProductResponse product;
    private Integer quantity;
}
