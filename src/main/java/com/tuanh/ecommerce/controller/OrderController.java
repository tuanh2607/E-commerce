package com.tuanh.ecommerce.controller;

import java.util.List;

import com.tuanh.ecommerce.dto.request.ChangeStatusOrderRequest;
import com.tuanh.ecommerce.enums.oder.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tuanh.ecommerce.dto.request.CheckoutRequest;
import com.tuanh.ecommerce.dto.response.OrderResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping 
    public ResponseEntity<Response<OrderResponse>> createOrder(@RequestBody CheckoutRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            Response.<OrderResponse>builder()
                    .result(orderService.createOrder(request))
                    .build()
        );
    }

    @GetMapping 
    public ResponseEntity<Response<List<OrderResponse>>> getAllMyHistoryOrders(){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
            Response.<List<OrderResponse>>builder()
                    .message("Get all my history orders successful")
                    .result(orderService.getAllMyHistoryOrders())
                    .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response<OrderResponse>> getMyHistoryOrderById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(
                Response.<OrderResponse>builder()
                        .message("Get history order successful")
                        .result(orderService.getMyHistoryOrderById(id))
                        .build()
        );
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Response<Void>> cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .message("Cancel order successful")
                        .build()
        );
    }

    @GetMapping("/admin/filter")
    public ResponseEntity<Response<Page<OrderResponse>>> filterOrders(
            @RequestParam(required = false) OrderStatus status,
            Pageable pageable) {

        return ResponseEntity.ok(
                Response.<Page<OrderResponse>>builder()
                        .result(orderService.filterOrders(status, pageable))
                        .message("Filter orders successful")
                        .build()
        );
    }

    @PatchMapping("/admin/{id}/status")
    public ResponseEntity<Response<Void>> changeStatusOrder(
            @PathVariable Long id,
            @RequestBody ChangeStatusOrderRequest request) {

        orderService.changeStatus(id, request.getStatus());

        return ResponseEntity.ok(
                Response.<Void>builder()
                        .message("Change order status successful")
                        .build()
        );
    }
}
