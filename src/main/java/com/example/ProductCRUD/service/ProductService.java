package com.example.ProductCRUD.service;

import com.example.ProductCRUD.DTO.ProductRequest;
import com.example.ProductCRUD.entity.Item;
import com.example.ProductCRUD.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product getById(Long id);
    Product create(ProductRequest req);
    Product update(Long id,ProductRequest req);
    void delete(Long id);
    List<Item> getItems(Long productId);
}
