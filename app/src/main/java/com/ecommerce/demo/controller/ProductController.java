package com.ecommerce.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.ecommerce.demo.model.Product;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @GetMapping
    public List<Product> getAllProducts() {
        return Arrays.asList(
            new Product(1, "Laptop", 85000),
            new Product(2, "Phone", 50000),
            new Product(3, "Headphones", 3000)
        );
    }
}

