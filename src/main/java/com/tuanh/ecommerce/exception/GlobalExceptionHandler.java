package com.tuanh.ecommerce.exception;

import com.tuanh.ecommerce.dto.response.Response;
import com.tuanh.ecommerce.enums.ErrorCode;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<Response<Void>> handlingAppException(AppException exception) {
        ErrorCode errorCode = exception.getCode();
        Response<Void> response =
                Response.<Void>builder()
                        .code(errorCode.getCode())
                        .message(errorCode.getMessage())
                        .build();
        return ResponseEntity.status(errorCode.getHttpStatus()).body(response);
    }

    @ExceptionHandler(InvalidBearerTokenException.class)
    public ResponseEntity<Response<Void>> handlingInvalidBearerTokenException(
            InvalidBearerTokenException exception) {
        Response<Void> response =
                Response.<Void>builder()
                        .code(ErrorCode.INVALID_BEARER_TOKEN.getCode())
                        .message(ErrorCode.INVALID_BEARER_TOKEN.getMessage())
                        .build();
        return ResponseEntity.status(ErrorCode.INVALID_BEARER_TOKEN.getHttpStatus()).body(response);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<Response<Void>> handlingAccessDeniedException(
            AuthorizationDeniedException exception) {
        Response<Void> response =
                Response.<Void>builder()
                        .code(ErrorCode.NOT_ENOUGH_PERMISSION.getCode())
                        .message(ErrorCode.NOT_ENOUGH_PERMISSION.getMessage())
                        .build();
        return ResponseEntity.status(ErrorCode.NOT_ENOUGH_PERMISSION.getHttpStatus())
                .body(response);
    }

    /** Annotation "@Valid" throw this exception */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response<Map<String, String>>> handlingMethodArgumentNotValidException(
            MethodArgumentNotValidException exception) {
        Map<String, String> errors = new HashMap<>();

        exception
                .getBindingResult()
                .getFieldErrors()
                .forEach(
                        error -> {
                            String fieldName = error.getField();
                            String errorMessage = error.getDefaultMessage();
                            errors.put(fieldName, errorMessage);
                        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(
                        Response.<Map<String, String>>builder()
                                .code(ErrorCode.INVALID_REQUEST.getCode())
                                .message(ErrorCode.INVALID_REQUEST.getMessage())
                                .result(errors)
                                .build());
    }
}
