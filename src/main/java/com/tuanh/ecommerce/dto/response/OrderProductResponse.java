package com.tuanh.ecommerce.dto.response;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class OrderProductResponse {
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal priceAtOrder;
}
 