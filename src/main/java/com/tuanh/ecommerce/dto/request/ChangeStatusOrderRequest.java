package com.tuanh.ecommerce.dto.request;

import com.tuanh.ecommerce.enums.oder.OrderStatus;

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
    private OrderStatus status;
}
