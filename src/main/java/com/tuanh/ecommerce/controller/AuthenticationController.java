package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.AuthenticationRequest;
import com.tuanh.ecommerce.dto.request.LogoutRequest;
import com.tuanh.ecommerce.dto.request.RefreshTokenRequest;
import com.tuanh.ecommerce.dto.response.AuthenticationResponse;
import com.tuanh.ecommerce.dto.response.RefreshTokenResponse;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.AuthenticationService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<Response<AuthenticationResponse>> login(
            @Valid @RequestBody AuthenticationRequest request) {
        return ResponseEntity.ok(
                Response.<AuthenticationResponse>builder()
                        .code(SuccessCode.LOGIN_SUCCESS.getCode())
                        .message(SuccessCode.LOGIN_SUCCESS.getMessage())
                        .result(authenticationService.authenticate(request))
                        .build());
    }

    /** Jwt will appear when user sent a POST request, It can be got to check the jwt */
    @PostMapping("/logout")
    public ResponseEntity<Response<Void>> logout(@Valid @RequestBody LogoutRequest request) {
        authenticationService.logout(request);
        return ResponseEntity.ok(
                Response.<Void>builder()
                        .message(SuccessCode.LOGOUT_SUCCESS.getMessage())
                        .code(SuccessCode.LOGOUT_SUCCESS.getCode())
                        .build());
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<Response<RefreshTokenResponse>> refreshToken(
            @Valid @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(
                Response.<RefreshTokenResponse>builder()
                        .code(SuccessCode.REFRESH_TOKEN_SUCCESS.getCode())
                        .message(SuccessCode.REFRESH_TOKEN_SUCCESS.getMessage())
                        .result(authenticationService.refreshToken(request))
                        .build());
    }
}
