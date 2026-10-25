package com.tuanh.ecommerce.dto.request;

import com.tuanh.ecommerce.enums.payment.PaymentMethod;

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
    private String shippingAddress;
    private PaymentMethod paymentMethod;
}
