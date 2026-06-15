package com.employee.management.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartitemRequest {
    private Long productId;
    private Integer quantity;
    private BigDecimal price;
}
