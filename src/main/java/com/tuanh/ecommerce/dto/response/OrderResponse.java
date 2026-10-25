package com.tuanh.ecommerce.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.tuanh.ecommerce.enums.oder.OrderStatus;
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
public class OrderResponse {
    private Long id;                  
    private OrderStatus status;       
    private String shippingAddress;   
    private PaymentMethod paymentMethod; 
    private BigDecimal totalAmount;   
    private LocalDateTime createdAt;  
    private List<OrderProductResponse> items; 
}