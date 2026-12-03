package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.ChangeStatusOrderRequest;
import com.tuanh.ecommerce.dto.request.CheckoutRequest;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.enums.oder.OrderStatus;
import com.tuanh.ecommerce.service.OrderService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Response<OrderResponse>> createOrder(
            @Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<OrderResponse>builder()
                                .code(SuccessCode.CREATE_ORDER_SUCCESS.getCode())
                                .message(SuccessCode.CREATE_ORDER_SUCCESS.getMessage())
                                .result(orderService.createOrder(request))
                                .build());
    }

    @GetMapping
    public ResponseEntity<Response<List<OrderResponse>>> getAllMyHistoryOrders() {
        return ResponseEntity.ok(
                Response.<List<OrderResponse>>builder()
                        .code(SuccessCode.GET_ORDERS_SUCCESS.getCode())
                        .message(SuccessCode.GET_ORDERS_SUCCESS.getMessage())
                        .result(orderService.getAllMyHistoryOrders())
                        .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<OrderResponse>> getMyHistoryOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(
                Response.<OrderResponse>builder()
                        .code(SuccessCode.GET_ORDER_SUCCESS.getCode())
                        .message(SuccessCode.GET_ORDER_SUCCESS.getMessage())
                        .result(orderService.getMyHistoryOrderById(id))
                        .build());
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Response<Void>> cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.CANCEL_ORDER_SUCCESS.getCode())
                        .message(SuccessCode.CANCEL_ORDER_SUCCESS.getMessage())
                        .build());
    }

    @GetMapping("/admin/filter")
    public ResponseEntity<Response<Page<OrderResponse>>> filterOrders(
            @RequestParam(required = false) OrderStatus status, Pageable pageable) {

        return ResponseEntity.ok(
                Response.<Page<OrderResponse>>builder()
                        .result(orderService.filterOrders(status, pageable))
                        .code(SuccessCode.FILTER_ORDERS_SUCCESS.getCode())
                        .message(SuccessCode.FILTER_ORDERS_SUCCESS.getMessage())
                        .build());
    }

    @PatchMapping("/admin/{id}/status")
    public ResponseEntity<Response<Void>> changeStatusOrder(
            @PathVariable Long id, @Valid @RequestBody ChangeStatusOrderRequest request) {

        orderService.changeStatus(id, request.getStatus());

        return ResponseEntity.ok(
                Response.<Void>builder()
                        .code(SuccessCode.UPDATE_ORDER_STATUS_SUCCESS.getCode())
                        .message(SuccessCode.UPDATE_ORDER_STATUS_SUCCESS.getMessage())
                        .build());
    }
}
