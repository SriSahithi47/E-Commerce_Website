package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return Arrays.asList(
            new Product(1L, "Wireless Headphones", 99.99, "Noise-cancelling over-ear headphones"),
            new Product(2L, "Mechanical Keyboard", 149.50, "RGB gaming keyboard with cherry MX switches"),
            new Product(3L, "Coffee Mug", 15.00, "Ceramic mug that keeps coffee hot for hours")
        );
    }
}
