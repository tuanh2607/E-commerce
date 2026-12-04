package com.tuanh.ecommerce.service;

import com.tuanh.ecommerce.dto.request.CheckoutRequest;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.entity.cart_order.Cart;
import com.tuanh.ecommerce.entity.cart_order.CartProduct;
import com.tuanh.ecommerce.entity.cart_order.Order;
import com.tuanh.ecommerce.entity.cart_order.OrderProduct;
import com.tuanh.ecommerce.entity.product.Product;
import com.tuanh.ecommerce.entity.user.User;
import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.enums.oder.OrderStatus;
import com.tuanh.ecommerce.enums.product.ProductStatus;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.mapper.OrderMapper;
import com.tuanh.ecommerce.repository.*;
import com.tuanh.ecommerce.util.SecurityUtils;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartProductRepository cartProductRepository;
    private final OrderMapper orderMapper;
    private final ProductRepository productRepository;

    @Transactional
    public OrderResponse createOrder(CheckoutRequest request) {
        User user =
                userRepository
                        .findWithCartByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));

        Cart cart = user.getCart();

        // If the cart does not contain any items
        if (cart == null || cart.getItems().isEmpty()) {
            throw new AppException(ErrorCode.CART_NOT_EXIST);
        }

        List<Long> productIds =
                cart.getItems().stream()
                        .map(item -> item.getProduct().getId())
                        .distinct()
                        .sorted()
                        .toList();

        Map<Long, Product> productMap =
                productRepository.findAllByIdInWithLock(productIds).stream()
                        .collect(Collectors.toMap(Product::getId, Function.identity()));

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartProduct cartItem : cart.getItems()) {
            Product product = productMap.get(cartItem.getProduct().getId());

            if (product == null
                    || product.isDeleted()
                    || product.getStatus() == ProductStatus.INACTIVE) {
                throw new AppException(ErrorCode.PRODUCT_NOT_EXIST);
            }

            if (cartItem.getQuantity() <= 0 || product.getQuantity() < cartItem.getQuantity()) {
                throw new AppException(ErrorCode.NOT_ENOUGH_STOCK);
            }

            BigDecimal itemTotal =
                    product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
        }

        Order order =
                Order.builder()
                        .user(user)
                        .shippingAddress(request.getShippingAddress())
                        .paymentMethod(request.getPaymentMethod())
                        .createdAt(LocalDateTime.now())
                        .status(OrderStatus.PENDING)
                        .totalAmount(totalAmount)
                        .build();

        for (CartProduct cartItem : cart.getItems()) {
            Product product = productMap.get(cartItem.getProduct().getId());

            int newQuantity = product.getQuantity() - cartItem.getQuantity();
            product.setQuantity(newQuantity);

            if (newQuantity == 0) {
                product.setStatus(ProductStatus.OUT_OF_STOCK);
            }

            OrderProduct orderProduct =
                    OrderProduct.builder()
                            .order(order)
                            .product(product)
                            .quantity(cartItem.getQuantity())
                            .priceAtOrder(product.getPrice())
                            .build();
            order.addItem(orderProduct);
        }
        orderRepository.save(order);
        cartProductRepository.deleteAllByCartId(cart.getId());

        return OrderResponse.builder()
                .id(order.getId())
                .status(order.getStatus())
                .shippingAddress(order.getShippingAddress())
                .paymentMethod(order.getPaymentMethod())
                .totalAmount(totalAmount)
                .createdAt(order.getCreatedAt())
                .items(
                        orderMapper.fromListOrderProductToListOrderProductResponse(
                                order.getOrderProducts()))
                .build();
    }

    public List<OrderResponse> getAllMyHistoryOrders() {
        String username = SecurityUtils.getCurrentUsernameInSecurityContext();
        if (username == null) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        List<Order> orders = orderRepository.findAllByUsername(username);
        return orders.stream().map(orderMapper::fromOrderToOrderResponse).toList();
    }

    public OrderResponse getMyHistoryOrderById(Long id) {
        String username = SecurityUtils.getCurrentUsernameInSecurityContext();

        if (username == null) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }

        Order order =
                orderRepository
                        .findByIdAndUser_Username(id, username)
                        .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_EXIST));

        return orderMapper.fromOrderToOrderResponse(order);
    }

    @Transactional
    public void cancelOrder(Long orderId) {
        String username = SecurityUtils.getCurrentUsernameInSecurityContext();

        if (username == null) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }

        Order order =
                orderRepository
                        .findByIdAndUser_Username(orderId, username)
                        .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_EXIST));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new AppException(ErrorCode.ORDER_CANNOT_BE_CANCELLED);
        }

        restoreStock(order);
        order.setStatus(OrderStatus.CANCELLED);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    public Page<OrderResponse> filterOrders(OrderStatus status, Pageable pageable) {

        Page<Order> orders =
                status == null
                        ? orderRepository.findAll(pageable)
                        : orderRepository.findByStatus(status, pageable);

        return orders.map(orderMapper::fromOrderToOrderResponse);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @Transactional
    public void changeStatus(Long orderId, OrderStatus newStatus) {
        Order order =
                orderRepository
                        .findById(orderId)
                        .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_EXIST));

        if (!isValidStatusTransition(order.getStatus(), newStatus)) {
            throw new AppException(ErrorCode.INVALID_ORDER_STATUS);
        }

        if (newStatus == OrderStatus.CANCELLED) {
            restoreStock(order);
        }

        order.setStatus(newStatus);
    }

    private boolean isValidStatusTransition(OrderStatus currentStatus, OrderStatus newStatus) {
        return switch (currentStatus) {
            case PENDING ->
                    newStatus == OrderStatus.CONFIRMED || newStatus == OrderStatus.CANCELLED;
            case CONFIRMED ->
                    newStatus == OrderStatus.SHIPPING || newStatus == OrderStatus.CANCELLED;
            case SHIPPING -> newStatus == OrderStatus.DELIVERED;
            case DELIVERED, CANCELLED -> false;
        };
    }

    private void restoreStock(Order order) {
        for (OrderProduct orderProduct : order.getOrderProducts()) {
            Product product = orderProduct.getProduct();

            int newQuantity = product.getQuantity() + orderProduct.getQuantity();

            product.setQuantity(newQuantity);

            if (!product.isDeleted() && product.getStatus() == ProductStatus.OUT_OF_STOCK) {
                product.setStatus(ProductStatus.ACTIVE);
            }
        }
    }
}
