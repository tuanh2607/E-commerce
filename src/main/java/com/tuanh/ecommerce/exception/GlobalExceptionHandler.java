package com.tuanh.ecommerce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.ErrorCode;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<Response<Void>> handlingAppException(AppException exception){
        Response<Void> response = Response.<Void>builder()
                                        .code(exception.getCode().getCode())
                                        .message(exception.getMessage())
                                        .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(InvalidBearerTokenException.class)
    public ResponseEntity<Response<Void>> handlingInvalidBearerTokenException(InvalidBearerTokenException exception){
        Response<Void> response = Response.<Void>builder()
                                        .code(ErrorCode.INVALID_BARER_TOKEN.getCode())
                                        .message(ErrorCode.INVALID_BARER_TOKEN.getMessage())
                                        .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<Response<Void>> handlingAccessDeniedException(AuthorizationDeniedException exception){
        Response<Void> response = Response.<Void>builder()
                .code(ErrorCode.NOT_ENOUGH_PERMISSION.getCode())
                .message(ErrorCode.NOT_ENOUGH_PERMISSION.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
