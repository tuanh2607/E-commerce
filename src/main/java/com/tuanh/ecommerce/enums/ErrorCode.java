package com.tuanh.ecommerce.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ErrorCode {
    USER_EXISTED(1001, "User already exists", HttpStatus.CONFLICT),
    USER_NOT_EXIST(1002, "User does not exist", HttpStatus.NOT_FOUND),
    INVALID_PASSWORD(1003, "Invalid username or password", HttpStatus.UNAUTHORIZED),
    ERROR_CREATE_TOKEN(1004, "Cannot create token", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_ROLE_NOT_EXIST(1005, "User role does not exist", HttpStatus.INTERNAL_SERVER_ERROR),
    ADMIN_ROLE_NOT_EXIST(1006, "Admin role does not exist", HttpStatus.INTERNAL_SERVER_ERROR),
    ERROR_TOKEN(1007, "Token is not valid", HttpStatus.UNAUTHORIZED),
    CATEGORY_NOT_EXIST(1008, "Category does not exist", HttpStatus.NOT_FOUND),
    AUTHENTICATION_REQUIRED(1009, "Authentication is required", HttpStatus.UNAUTHORIZED),
    PRODUCT_NOT_EXIST(1010, "Product does not exist", HttpStatus.NOT_FOUND),
    CART_NOT_EXIST(1011, "Cart does not exist", HttpStatus.NOT_FOUND),
    INVALID_BEARER_TOKEN(1012, "Bearer token is not valid", HttpStatus.UNAUTHORIZED),
    ERROR_UPDATE_STOCK(1013, "Stock quantity cannot be negative", HttpStatus.BAD_REQUEST),
    NOT_ENOUGH_PERMISSION(
            1014, "You do not have enough permissions to access", HttpStatus.FORBIDDEN),
    ORDER_NOT_EXIST(1015, "Order does not exist", HttpStatus.NOT_FOUND),
    ORDER_CANNOT_BE_CANCELLED(1016, "Order cannot be cancelled", HttpStatus.BAD_REQUEST),
    INVALID_ORDER_STATUS(1017, "Invalid order status transition", HttpStatus.BAD_REQUEST),
    NOT_ENOUGH_STOCK(1018, "Not enough product stock", HttpStatus.CONFLICT),
    INVALID_CATEGORY_PARENT(1019, "Category cannot be its own parent", HttpStatus.BAD_REQUEST),
    CATEGORY_HAS_CHILDREN(1020, "Category has child categories", HttpStatus.CONFLICT),
    CATEGORY_HAS_PRODUCTS(1021, "Category has products", HttpStatus.CONFLICT),
    UNAUTHENTICATED(1022, "Authentication failed", HttpStatus.UNAUTHORIZED),
    INVALID_REQUEST(4001, "Request validation failed", HttpStatus.BAD_REQUEST);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;
}
