package com.example.demo.service.impl;
import com.example.demo.model.dto.OrderDto;
import com.example.demo.model.dto.ProductDto;
import com.example.demo.model.entity.OrderEntity;
import com.example.demo.model.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productrepository;

    @Override
    public List<ProductDto> getProducts() {
        List<ProductDto> productDtos = new ArrayList<>();
        List<ProductEntity> productEntities = productrepository.findAll();
        for(ProductEntity p : productEntities){
            ProductDto dto = new ProductDto();

            dto.setProductId(p.getProductId());
            dto.setProductName(p.getProductName());
            dto.setCategory(p.getCategory());
            dto.setPrice(p.getPrice());
            dto.setStockQuantity(p.getStockQuantity());

            List<OrderEntity> orderEntities = p.getOrderEntities();
            List<OrderDto> orderDtos = new ArrayList<>();
            for(OrderEntity orderEntity : orderEntities){
                OrderDto orderDto = new OrderDto();
                orderDto.setOrderDate(orderEntity.getOrderDate());
                orderDto.setQuantity(orderEntity.getQuantity());
                orderDto.setOrderId(orderEntity.getOrderId());
                orderDto.setTotalAmount(orderEntity.getTotalAmount());
                orderDtos.add(orderDto);
            }
            dto.setOrderDtos(orderDtos);
            productDtos.add(dto);
        }
        return productDtos;
    }

    @Override
    public void createProduct(ProductDto productDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProductName(productDto.getProductName());
        productEntity.setCategory(productDto.getCategory());
        productEntity.setPrice(productDto.getPrice());
        productEntity.setStockQuantity(productDto.getStockQuantity());

        productrepository.save(productEntity);
    }

    @Override
    public void updateProduct(Integer id, String name) {
        ProductEntity productEntity = productrepository.findById(id).get();
        productEntity.setProductName(name);
        productrepository.save(productEntity);
    }

    @Override
    public void deleteProduct(Integer id) {
        productrepository.deleteById(id);
    }
}