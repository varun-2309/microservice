package com.example.productservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id) {
        if (id == 101) {
            return new Product(101, "Laptop", 50000.0);
        }
        if (id == 102) {
            return new Product(102, "Mobile", 20000.0);
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found: " + id);
    }
}
