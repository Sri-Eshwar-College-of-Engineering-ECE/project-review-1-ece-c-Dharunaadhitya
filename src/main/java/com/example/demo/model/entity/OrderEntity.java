package com.example.demo.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Setter
@Getter
@Entity
@Table(name="orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="order_id")
    private Integer orderId;
    @ManyToOne
    @JoinColumn (name="product_id")
    private ProductEntity productEntity;
    @Column(name="quantity")
    private Integer quantity;
    @Column(name="order_date")
    private Date orderDate;
    @Column(name="total_amount")
    private Double totalAmount;
}
