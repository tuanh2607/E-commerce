package com.tuanh.ecommerce.mapper;

import com.tuanh.ecommerce.dto.response.OrderProductResponse;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.entity.cart_order.Order;
import com.tuanh.ecommerce.entity.cart_order.OrderProduct;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(source = "orderProducts", target = "items")
    OrderResponse fromOrderToOrderResponse(Order order);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    OrderProductResponse fromOrderProductToOrderProductResponse(OrderProduct orderProduct);

    List<OrderProductResponse> fromListOrderProductToListOrderProductResponse(
            List<OrderProduct> list);
}
