package com.example.ProductCRUD.controller;

import com.example.ProductCRUD.DTO.ProductRequest;
import com.example.ProductCRUD.entity.Item;
import com.example.ProductCRUD.entity.Product;
import com.example.ProductCRUD.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping
    public List<Product> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product one(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Product create(@Valid @RequestBody ProductRequest req){
        return service.create(req);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @Valid @RequestBody ProductRequest req){
        return service.update(id,req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @GetMapping("/{id}/items")
    public List<Item> items(@PathVariable Long id){
        return service.getItems(id);
    }
}