package com.tuanh.ecommerce.dto.request;

import com.tuanh.ecommerce.enums.payment.PaymentMethod;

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
public class CheckoutRequest {
    @NotNull(message = "This field must be not null")
    private String shippingAddress;

    @NotNull(message = "This field must be not null")
    private PaymentMethod paymentMethod;
}
