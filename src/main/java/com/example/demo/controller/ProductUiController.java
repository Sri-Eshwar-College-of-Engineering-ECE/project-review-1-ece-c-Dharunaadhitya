package com.example.demo.controller;

import com.example.demo.model.dto.ProductDto;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProductUiController {
    @Autowired
    private ProductService productservice;
    @GetMapping("ui/All")
    public String getAll(Model model){
        List<ProductDto> products = productservice.getProducts();
        model.addAttribute("products",products);
        return "products";
    }
    @GetMapping("ui/createProduct")
    public String showCreateForm(Model model){
       ProductDto productDto = new ProductDto();
       model.addAttribute("product",productDto);
       return "create-product";
    }
    @PostMapping("ui/createProduct")
    public String submitCreateProduct(@ModelAttribute ProductDto productDto){
        productservice.createProduct(productDto);
        return "redirect:/ui/All";
    }
}
