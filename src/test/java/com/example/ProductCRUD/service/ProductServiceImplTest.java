package com.example.ProductCRUD.service;

import com.example.ProductCRUD.DTO.ItemRequest;
import com.example.ProductCRUD.DTO.ProductRequest;
import com.example.ProductCRUD.entity.Item;
import com.example.ProductCRUD.entity.Product;
import com.example.ProductCRUD.repository.ItemRepository;
import com.example.ProductCRUD.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    ProductRepository repo;

    @Mock
    ItemRepository itemRepo;

    @InjectMocks
    ProductServiceImpl service;

    // ---------- GET ALL ----------
    @Test
    void shouldReturnAllProducts() {
        Product p = new Product();
        when(repo.findAll()).thenReturn(List.of(p));

        List<Product> result = service.getAll();

        assertEquals(1, result.size());
        verify(repo).findAll();
    }

    // ---------- GET BY ID ----------
    @Test
    void shouldReturnProductById() {
        Product p = new Product();
        when(repo.findById(1L)).thenReturn(Optional.of(p));

        Product result = service.getById(1L);

        assertNotNull(result);
        verify(repo).findById(1L);
    }

    @Test
    void shouldThrowIfProductNotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.getById(1L));
    }

    // ---------- CREATE ----------
    @Test
    void shouldCreateProductWithoutItems() {
        ProductRequest req = new ProductRequest();
        req.setProductName("Laptop");
        req.setCreatedBy("Sagar");

        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));

        Product result = service.create(req);

        assertEquals("Laptop", result.getProductName());
        verify(repo).save(any());
    }

    @Test
    void shouldCreateProductWithItems() {
        ItemRequest itemReq = new ItemRequest();
        itemReq.setQuantity(5);

        ProductRequest req = new ProductRequest();
        req.setProductName("Phone");
        req.setCreatedBy("Admin");
        req.setItems(List.of(itemReq));

        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));

        Product result = service.create(req);

        assertEquals(1, result.getItems().size());
        assertEquals(5, result.getItems().get(0).getQuantity());
    }

    // ---------- UPDATE ----------
    @Test
    void shouldUpdateExistingProduct() {

        Product existing = new Product();
        existing.setId(1L);

        Item item = new Item();
        item.setId(10L);
        item.setQuantity(2);
        existing.setItems(new ArrayList<>(List.of(item)));

        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));

        ItemRequest updateItem = new ItemRequest();
        updateItem.setId(10L);
        updateItem.setQuantity(99);

        ProductRequest req = new ProductRequest();
        req.setProductName("Updated");
        req.setCreatedBy("Editor");
        req.setItems(List.of(updateItem));

        Product result = service.update(1L, req);

        assertEquals("Updated", result.getProductName());
        assertEquals(99, result.getItems().get(0).getQuantity());
    }

    @Test
    void shouldAddNewItemWhenUpdating() {

        Product existing = new Product();
        existing.setId(1L);
        existing.setItems(new java.util.ArrayList<>());

        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));

        ItemRequest newItem = new ItemRequest();
        newItem.setQuantity(7);

        ProductRequest req = new ProductRequest();
        req.setProductName("Test");
        req.setCreatedBy("User");
        req.setItems(List.of(newItem));

        Product result = service.update(1L, req);

        assertEquals(1, result.getItems().size());
        assertEquals(7, result.getItems().get(0).getQuantity());
    }

    // ---------- DELETE ----------
    @Test
    void shouldDeleteProduct() {
        service.delete(1L);
        verify(repo).deleteById(1L);
    }

    // ---------- GET ITEMS ----------
    @Test
    void shouldReturnItemsByProductId() {
        Item item = new Item();
        when(itemRepo.findByProductId(1L)).thenReturn(List.of(item));

        List<Item> result = service.getItems(1L);

        assertEquals(1, result.size());
        verify(itemRepo).findByProductId(1L);
    }
}