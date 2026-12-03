package com.tuanh.ecommerce.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.tuanh.ecommerce.configuration.SecurityConfig;
import com.tuanh.ecommerce.dto.request.CreateProductRequest;
import com.tuanh.ecommerce.security.CustomJwtAuthenticationEntryPoint;
import com.tuanh.ecommerce.security.CustomJwtDecoder;
import com.tuanh.ecommerce.service.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, CustomJwtAuthenticationEntryPoint.class})
class ProductControllerTest {

    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @MockitoBean private ProductService productService;

    @MockitoBean private JwtAuthenticationConverter jwtAuthenticationConverter;

    @MockitoBean private CustomJwtDecoder customJwtDecoder;

    @Test
    @WithMockUser(authorities = "USER")
    void createProduct_shouldReturn401_withUserRole() throws Exception {
        CreateProductRequest request =
                CreateProductRequest.builder()
                        .name("Laptop")
                        .price(new BigDecimal("1200.00"))
                        .quantity(10)
                        .category(1L)
                        .build();

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Create product successful"));

        verify(productService).createProduct(any(CreateProductRequest.class));
    }

    @Test
    void createProduct_whenMissingRequiredField_shouldReturn400() throws Exception {
        String invalidRequest =
                """
                {"name":"Laptop","price":1200,"quantity":10}
                """;

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }
}
