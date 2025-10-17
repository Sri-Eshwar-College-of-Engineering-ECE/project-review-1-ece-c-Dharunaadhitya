package com.example.demo.controller;

import com.example.demo.model.dto.OrderDto;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public String getOrderStatus(){
        return orderService.getOrder();
    }

    @GetMapping("/showorders")
    public List<OrderDto> showOrders(){
        return orderService.showOrders();
    }

    @PutMapping("/placeorder")
    public void placeOrder(@RequestBody OrderDto orderDto){
        orderService.placeOrder(orderDto);
    }

}