package com.tuanh.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<Response<Void>> getHistoryOrderById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(null);
    }
}
