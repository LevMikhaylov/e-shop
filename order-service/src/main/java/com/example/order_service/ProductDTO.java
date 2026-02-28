package com.example.order_service;

import java.math.BigDecimal;



import lombok.Data;
@Data
public class ProductDTO {
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
}
