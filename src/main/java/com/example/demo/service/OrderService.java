package com.example.demo.service;

import com.example.demo.model.dto.OrderDto;

import java.util.List;

public interface OrderService {
    String getOrder();
    List<OrderDto> showOrders();
    void placeOrder(OrderDto orderDto);
}