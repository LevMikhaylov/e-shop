package com.example.product_service;
import org.mapstruct.MappingTarget;
public interface ProductMapper {
    Product toEntity(ProductRequest request);
    ProductResponse toResponse(Product product);
    void updateEntity(ProductRequest request, @MappingTarget Product product);
}