package com.tuanh.ecommerce.service;

import com.tuanh.ecommerce.dto.request.AddToCartRequest;
import com.tuanh.ecommerce.dto.request.UpdateCartItemRequest;
import com.tuanh.ecommerce.dto.response.CartResponse;
import com.tuanh.ecommerce.entity.cart_order.Cart;
import com.tuanh.ecommerce.entity.cart_order.CartProduct;
import com.tuanh.ecommerce.entity.product.Product;
import com.tuanh.ecommerce.entity.user.User;
import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.enums.product.ProductStatus;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.mapper.CartMapper;
import com.tuanh.ecommerce.repository.CartProductRepository;
import com.tuanh.ecommerce.repository.ProductRepository;
import com.tuanh.ecommerce.repository.UserRepository;
import com.tuanh.ecommerce.util.SecurityUtils;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CartService {
    private final UserRepository userRepository;
    private final CartMapper cartMapper;
    private final CartProductRepository cartProductRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void addToCart(AddToCartRequest request) {
        User user =
                userRepository
                        .findByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));
        Product product =
                productRepository
                        .findById(request.getProductId())
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));

        if (product.isDeleted() || product.getStatus() == ProductStatus.INACTIVE) {
            throw new AppException(ErrorCode.PRODUCT_NOT_EXIST);
        }
        CartProduct cartProduct =
                cartProductRepository
                        .findByCartAndProduct(user.getCart(), product)
                        .orElseGet(
                                () ->
                                        CartProduct.builder()
                                                .cart(user.getCart())
                                                .product(product)
                                                .quantity(0)
                                                .build());
        int newQuantity = cartProduct.getQuantity() + request.getQuantity();
        if (product.getQuantity() < newQuantity) {
            throw new AppException(ErrorCode.NOT_ENOUGH_STOCK);
        }
        cartProduct.setQuantity(newQuantity);
        cartProductRepository.save(cartProduct);
    }

    public CartResponse getProductsInCart() {
        User user =
                userRepository
                        .findWithCartByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));
        return cartMapper.fromCartToCartResponse(user.getCart());
    }

    @Transactional // Dirty checking
    public CartResponse updateCartItem(Long productId, UpdateCartItemRequest request) {

        User user =
                userRepository
                        .findWithCartByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));

        Cart cart = user.getCart();
        CartProduct cartProduct =
                cart.getItems().stream()
                        .filter(item -> Objects.equals(item.getProduct().getId(), productId))
                        .findFirst()
                        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_EXIST));

        Product product = cartProduct.getProduct();

        if (product.isDeleted() || product.getStatus() == ProductStatus.INACTIVE) {
            throw new AppException(ErrorCode.PRODUCT_NOT_EXIST);
        }

        if (request.getQuantity() > product.getQuantity()) {
            throw new AppException(ErrorCode.NOT_ENOUGH_STOCK);
        }

        cartProduct.setQuantity(request.getQuantity());
        return cartMapper.fromCartToCartResponse(user.getCart());
    }

    @Transactional
    public CartResponse removeCartItem(Long productId) {
        User user =
                userRepository
                        .findByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));
        Cart cart = user.getCart();

        CartProduct cartProduct =
                cart.getItems().stream()
                        .filter(item -> Objects.equals(item.getProduct().getId(), productId))
                        .findFirst()
                        .orElseThrow(() -> new AppException(ErrorCode.CART_NOT_EXIST));

        user.getCart().removeItem(cartProduct);

        return cartMapper.fromCartToCartResponse(user.getCart());
    }

    @Transactional
    public void clearCart() {
        User user =
                userRepository
                        .findByUsername(SecurityUtils.getCurrentUsernameInSecurityContext())
                        .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXIST));

        cartProductRepository.deleteAll(user.getCart().getItems());
        user.getCart().getItems().clear();
    }
}
