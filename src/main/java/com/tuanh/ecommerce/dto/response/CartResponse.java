package com.tuanh.ecommerce.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CartResponse {
    private UserResponse user;
    private List<CartProductResponse> items;
}
