package com.employee.management.model;

import jakarta.persistence.*;
import org.hibernate.action.internal.OrphanRemovalAction;
import tools.jackson.databind.BeanProperty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class OrderItem {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    private BigDecimal totalAmount;
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PENDING;
    @OneToMany(mappedBy = "order" cascade = CascadeType.ALL, OrphanRemoval = true)
    List<OrderItem> items = new ArrayList<>()

    private Order order;
}
