package com.example.demo.service;

import com.example.demo.model.dto.ProductDto;
import com.example.demo.model.entity.OrderEntity;
import com.example.demo.model.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    public void testAllProducts() {
        List<ProductEntity> entities = new ArrayList<>();

        ProductEntity productEntity = new ProductEntity();

        productEntity.setProductId(1);
        productEntity.setProductName("Test Product");
        productEntity.setCategory("Snacks");
        productEntity.setPrice(100.0);
        productEntity.setStockQuantity(12);

        List<OrderEntity> orderEntities = new ArrayList<>();
        OrderEntity order = new OrderEntity();
        order.setOrderId(100);
        order.setQuantity(2);
        order.setTotalAmount(100.0);
        orderEntities.add(order);


        productEntity.setOrderEntities(orderEntities);
        entities.add(productEntity);

        when(productRepository.findAll()).thenReturn(entities);

        List<ProductDto> dtos = productService.getProducts();

        assertEquals(dtos.size(),entities.size());


    }
}