package com.example.demo.service.impl;

import com.example.demo.controller.OrderController;
import com.example.demo.model.dto.OrderDto;
import com.example.demo.model.entity.OrderEntity;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.OrderService;
import jakarta.persistence.criteria.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public String getOrder() {
        return "The Product is Ordered Successfully";
    }

    @Override
    public List<OrderDto> showOrders(){
        List<OrderDto> orderdtos = new ArrayList<>();
        List<OrderEntity> orderentity = orderRepository.findAll();

        for(OrderEntity o : orderentity){
            OrderDto orderdto = new OrderDto();
            orderdto.setOrderDate(o.getOrderDate());
            orderdto.setOrderId(o.getOrderId());
//            orderdto.setProductId(o.getProductId());
            orderdto.setQuantity(o.getQuantity());
            orderdto.setTotalAmount(o.getTotalAmount());

            orderdtos.add(orderdto);
        }

        return orderdtos;
    }

    @Override
    public void placeOrder(OrderDto orderDto) {
        OrderEntity orderEntity = new OrderEntity();
//        orderEntity.setProductId(orderDto.getProductId());
        orderEntity.setOrderDate(orderDto.getOrderDate());
        orderEntity.setQuantity(orderDto.getQuantity());
        orderEntity.setTotalAmount(orderDto.getTotalAmount());

        orderRepository.save(orderEntity);

    }
}
