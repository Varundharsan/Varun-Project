package com.employee.management.model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity(name = "orders")
@AllArgsConstructor
@RequiredArgsConstructor
public class Order {
    private Long id;
    private Student student;
    private BigDecimal totalAmount;
    private OrderStatus status = OrderStatus.PENDING;
    List<OrderItem> items = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

