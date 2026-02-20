package com.example.ProductCRUD.controller;

import com.example.ProductCRUD.DTO.ProductRequest;
import com.example.ProductCRUD.entity.Item;
import com.example.ProductCRUD.entity.Product;
import com.example.ProductCRUD.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService service;

    @InjectMocks
    private ProductController controller;

    // ---------- GET ALL ----------
    @Test
    void shouldReturnAllProducts() {
        Product p = new Product();
        p.setId(1L);
        p.setProductName("Laptop");

        when(service.getAll()).thenReturn(List.of(p));

        List<Product> result = controller.all();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getProductName());
        verify(service).getAll();
    }

    // ---------- GET BY ID ----------
    @Test
    void shouldReturnProductById() {
        Product p = new Product();
        p.setId(1L);
        p.setProductName("Phone");

        when(service.getById(1L)).thenReturn(p);

        Product result = controller.one(1L);

        assertEquals("Phone", result.getProductName());
        verify(service).getById(1L);
    }

    // ---------- CREATE ----------
    @Test
    void shouldCreateProduct() {
        ProductRequest req = new ProductRequest();
        req.setProductName("Tablet");

        Product saved = new Product();
        saved.setId(1L);
        saved.setProductName("Tablet");

        when(service.create(req)).thenReturn(saved);

        Product result = controller.create(req);

        assertNotNull(result);
        assertEquals("Tablet", result.getProductName());
        verify(service).create(req);
    }

    // ---------- UPDATE ----------
    @Test
    void shouldUpdateProduct() {
        ProductRequest req = new ProductRequest();
        req.setProductName("Updated");

        Product updated = new Product();
        updated.setId(1L);
        updated.setProductName("Updated");

        when(service.update(1L, req)).thenReturn(updated);

        Product result = controller.update(1L, req);

        assertEquals("Updated", result.getProductName());
        verify(service).update(1L, req);
    }

    // ---------- DELETE ----------
    @Test
    void shouldDeleteProduct() {
        doNothing().when(service).delete(1L);

        controller.delete(1L);

        verify(service).delete(1L);
    }

    // ---------- GET ITEMS ----------
    @Test
    void shouldReturnItemsOfProduct() {
        Item item = new Item();
        item.setId(1L);

        when(service.getItems(1L)).thenReturn(List.of(item));

        List<Item> result = controller.items(1L);

        assertEquals(1, result.size());
        verify(service).getItems(1L);
    }
}