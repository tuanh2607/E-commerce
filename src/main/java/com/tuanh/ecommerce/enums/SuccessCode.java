package com.tuanh.ecommerce.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SuccessCode {
    LOGIN_SUCCESS(2001, "Login successful"),
    LOGOUT_SUCCESS(2002, "Logout successful"),
    REFRESH_TOKEN_SUCCESS(2003, "Refresh token successful"),
    CREATE_USER_SUCCESS(2004, "Create user successful"),
    GET_CURRENT_USER_SUCCESS(2005, "Get current user successful"),

    GET_PRODUCTS_SUCCESS(2101, "Get products successful"),
    GET_PRODUCT_SUCCESS(2102, "Get product successful"),
    CREATE_PRODUCT_SUCCESS(2103, "Create product successful"),
    UPDATE_PRODUCT_SUCCESS(2104, "Update product successful"),
    UPDATE_STOCK_SUCCESS(2105, "Update stock successful"),
    DISABLE_PRODUCT_SUCCESS(2106, "Disable product successful"),

    GET_CATEGORIES_SUCCESS(2110, "Get categories successful"),
    GET_CATEGORY_SUCCESS(2111, "Get category successful"),
    CREATE_CATEGORY_SUCCESS(2112, "Create category successful"),
    UPDATE_CATEGORY_SUCCESS(2113, "Update category successful"),
    DELETE_CATEGORY_SUCCESS(2114, "Delete category successful"),
    CREATE_IMAGE_SUCCESS(2115, "Create image successful"),

    GET_CART_SUCCESS(2201, "Get cart successful"),
    ADD_CART_ITEM_SUCCESS(2202, "Add item to cart successful"),
    UPDATE_CART_ITEM_SUCCESS(2203, "Update cart item successful"),
    REMOVE_CART_ITEM_SUCCESS(2204, "Remove cart item successful"),
    CLEAR_CART_SUCCESS(2205, "Clear cart successful"),

    CREATE_ORDER_SUCCESS(2301, "Create order successful"),
    GET_ORDERS_SUCCESS(2302, "Get orders successful"),
    GET_ORDER_SUCCESS(2303, "Get order successful"),
    CANCEL_ORDER_SUCCESS(2304, "Cancel order successful"),
    FILTER_ORDERS_SUCCESS(2305, "Filter orders successful"),
    UPDATE_ORDER_STATUS_SUCCESS(2306, "Update order status successful");

    private final int code;
    private final String message;
}
