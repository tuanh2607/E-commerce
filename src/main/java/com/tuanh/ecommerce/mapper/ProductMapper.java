package com.tuanh.ecommerce.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.tuanh.ecommerce.dto.response.ImageResponse;
import com.tuanh.ecommerce.dto.response.ProductResponse;
import com.tuanh.ecommerce.entity.product.Image;
import com.tuanh.ecommerce.entity.product.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    List<ProductResponse> fromListProductToListProductResponse(List<Product> products);
    ProductResponse fromProductToProductResponse(Product product);
    ImageResponse fromImageToImageResponse(Image image);
}
