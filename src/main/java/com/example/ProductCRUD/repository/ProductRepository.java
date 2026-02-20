package com.example.ProductCRUD.repository;

import com.example.ProductCRUD.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long>{}
