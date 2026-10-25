package com.tuanh.ecommerce.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tuanh.ecommerce.dto.response.OrderProductResponse;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.entity.cart_order.Order;
import com.tuanh.ecommerce.entity.cart_order.OrderProduct;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(source = "orderProducts", target = "items")
    OrderResponse fromOrderToOrderResponse(Order order);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    public OrderProductResponse fromOrderProductToOrderProductResponse(OrderProduct orderProduct);

    public List<OrderProductResponse> fromListOrderProductToListOrderProductResponse(List<OrderProduct> list);
}
