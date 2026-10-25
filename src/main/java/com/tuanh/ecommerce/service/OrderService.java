package com.tuanh.ecommerce.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tuanh.ecommerce.dto.request.CheckoutRequest;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.entity.cart_order.Cart;
import com.tuanh.ecommerce.entity.cart_order.Order;
import com.tuanh.ecommerce.entity.cart_order.OrderProduct;
import com.tuanh.ecommerce.entity.user.User;
import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.enums.oder.OrderStatus;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.mapper.OrderMapper;
import com.tuanh.ecommerce.mapper.ProductMapper;
import com.tuanh.ecommerce.repository.CartProductRepository;
import com.tuanh.ecommerce.repository.OrderProductRepository;
import com.tuanh.ecommerce.repository.OrderRepository;
import com.tuanh.ecommerce.repository.UserRepository;
import com.tuanh.ecommerce.util.SecurityUtils;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderProductRepository orderProductRepository;
    private final UserRepository userRepository;
    private final CartProductRepository cartProductRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse createOrder(CheckoutRequest request){
        User user = userRepository.findByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));

        Cart cart = user.getCart();
        if(cart == null || cart.getItems().isEmpty()){
            throw new AppException(ErrorCode.CART_NOT_EXIST);
        }
        BigDecimal totalAmount = cart.getItems().stream()
                                    .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                                    .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));
        Order order = Order.builder()
                        .user(user)
                        .shippingAddress(request.getShippingAddress())
                        .paymentMethod(request.getPaymentMethod())
                        .createdAt(LocalDateTime.now())
                        .status(OrderStatus.PENDING)
                        .totalAmount(totalAmount)
                        .build();
        orderRepository.save(order);

        List<OrderProduct> orderProducts = cart.getItems().stream().map(
            cartItem -> {
                return OrderProduct.builder()
                .order(order)
                .product(cartItem.getProduct())
                .quantity(cartItem.getQuantity())
                .priceAtOrder(cartItem.getProduct().getPrice())
                .build();
            }
        ).toList();

        orderProductRepository.saveAll(orderProducts);
        cartProductRepository.deleteAll(cart.getItems());
        
        return OrderResponse.builder()
                    .id(order.getId())
                    .status(order.getStatus())
                    .shippingAddress(order.getShippingAddress())
                    .paymentMethod(order.getPaymentMethod())
                    .totalAmount(totalAmount)
                    .createdAt(order.getCreatedAt())
                    .items(orderMapper.fromListOrderProductToListOrderProductResponse(orderProducts))
                    .build();
    }

    public List<OrderResponse> getAllMyHistoryOrders(){
        User user = userRepository.findByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));
        List<Order> orders = orderRepository.findByUser(user);
        return orders.stream().map(orderMapper::fromOrderToOrderResponse).toList();
    }
}
