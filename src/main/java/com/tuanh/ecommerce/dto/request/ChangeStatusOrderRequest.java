package com.tuanh.ecommerce.dto.request;

import com.tuanh.ecommerce.enums.oder.OrderStatus;

import jakarta.validation.constraints.NotNull;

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
public class ChangeStatusOrderRequest {
    @NotNull(message = "This field must be not null")
    private OrderStatus status;
}
