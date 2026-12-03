package com.tuanh.ecommerce.controller;

import com.tuanh.ecommerce.dto.request.CreateImageRequest;
import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.SuccessCode;
import com.tuanh.ecommerce.service.ProductImageService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/images")
@RequiredArgsConstructor
public class ImageController {
    private final ProductImageService imageService;

    @PostMapping
    public ResponseEntity<Response<Void>> createImage(
            @Valid @RequestBody CreateImageRequest request) {
        imageService.createImage(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.<Void>builder()
                                .code(SuccessCode.CREATE_IMAGE_SUCCESS.getCode())
                                .message(SuccessCode.CREATE_IMAGE_SUCCESS.getMessage())
                                .build());
    }
}
