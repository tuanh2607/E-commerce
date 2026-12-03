package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.AddToCartRequest;
import com.tuanh.ecommerce.dto.request.UpdateCartItemRequest;
import com.tuanh.ecommerce.dto.response.CartResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.CartService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    @PostMapping("/items")
    public ResponseEntity<Response<Void>> addToCart(@Valid @RequestBody AddToCartRequest request) {
        cartService.addToCart(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<Void>builder()
                                .code(SuccessCode.ADD_CART_ITEM_SUCCESS.getCode())
                                .message(SuccessCode.ADD_CART_ITEM_SUCCESS.getMessage())
                                .build());
    }

    @GetMapping
    public ResponseEntity<Response<CartResponse>> getCart() {
        return ResponseEntity.ok(
                Response.<CartResponse>builder()
                        .code(SuccessCode.GET_CART_SUCCESS.getCode())
                        .message(SuccessCode.GET_CART_SUCCESS.getMessage())
                        .result(cartService.getProductsInCart())
                        .build());
    }

    @PatchMapping("/items/{productId}")
    public ResponseEntity<Response<CartResponse>> editCart(
            @PathVariable("productId") Long productId,
            @Valid @RequestBody UpdateCartItemRequest request) {
        return ResponseEntity.ok(
                Response.<CartResponse>builder()
                        .code(SuccessCode.UPDATE_CART_ITEM_SUCCESS.getCode())
                        .message(SuccessCode.UPDATE_CART_ITEM_SUCCESS.getMessage())
                        .result(cartService.updateCartItem(productId, request))
                        .build());
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Response<CartResponse>> removeItem(
            @PathVariable("productId") Long productId) {
        return ResponseEntity.ok(
                Response.<CartResponse>builder()
                        .code(SuccessCode.REMOVE_CART_ITEM_SUCCESS.getCode())
                        .message(SuccessCode.REMOVE_CART_ITEM_SUCCESS.getMessage())
                        .result(cartService.removeCartItem(productId))
                        .build());
    }

    @DeleteMapping
    public ResponseEntity<Response<Void>> deleteCart() {
        cartService.clearCart();
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.CLEAR_CART_SUCCESS.getCode())
                        .message(SuccessCode.CLEAR_CART_SUCCESS.getMessage())
                        .build());
    }
}
