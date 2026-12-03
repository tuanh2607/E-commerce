package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.UserCreationRequest;
import com.tuanh.ecommerce.dto.response.GetInfoUserResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.dto.response.UserResponse;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.UserService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Response<UserResponse>> createUser(
            @Valid @RequestBody UserCreationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<UserResponse>builder()
                                .code(SuccessCode.CREATE_USER_SUCCESS.getCode())
                                .message(SuccessCode.CREATE_USER_SUCCESS.getMessage())
                                .result(userService.createUser(request))
                                .build());
    }

    @GetMapping("/me")
    public ResponseEntity<Response<GetInfoUserResponse>> getMyInfo() {
        return ResponseEntity.ok(
                Response.<GetInfoUserResponse>builder()
                        .code(SuccessCode.GET_CURRENT_USER_SUCCESS.getCode())
                        .message(SuccessCode.GET_CURRENT_USER_SUCCESS.getMessage())
                        .result(userService.getMyInfo())
                        .build());
    }
}
