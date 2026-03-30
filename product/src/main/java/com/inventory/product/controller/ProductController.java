package com.inventory.product.controller;
import com.inventory.product.entity.Product;
import com.inventory.product.request.ProductRequest;
import com.inventory.product.response.ProductResponse;
import com.inventory.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @PostMapping

        public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) {
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(service.create(request));
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable String id) {
        return service.getById(id);
    }
}
