package com.tuanh.ecommerce.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddToCartRequest {
    @NotNull(message = "This field must be not null")
    private Long productId;

    @NotNull(message = "Quantity must be not null")
    @Positive(message = "Quantity must be positive")
    private Integer quantity;
}
