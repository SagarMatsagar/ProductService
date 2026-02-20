package com.example.ProductCRUD.service;

import com.example.ProductCRUD.DTO.ItemRequest;
import com.example.ProductCRUD.DTO.ProductRequest;
import com.example.ProductCRUD.entity.Item;
import com.example.ProductCRUD.entity.Product;
import com.example.ProductCRUD.repository.ItemRepository;
import com.example.ProductCRUD.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ItemRepository itemRepo;

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product getById(Long id){
        return repo.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found"));
    }

    public Product create(ProductRequest req){

        Product product = new Product();
        product.setProductName(req.getProductName());
        product.setCreatedBy(req.getCreatedBy());
        product.setCreatedOn(LocalDateTime.now());

        if(req.getItems()!=null){
            List<Item> items = req.getItems().stream().map(i -> {
                Item item = new Item();
                item.setQuantity(i.getQuantity());
                item.setProduct(product);
                return item;
            }).toList();

            product.setItems(items);
        }

        return repo.save(product);
    }

    @Transactional
    public Product update(Long id, ProductRequest req){

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(req.getProductName());
        product.setModifiedBy(req.getCreatedBy());
        product.setModifiedOn(LocalDateTime.now());

        Map<Long, Item> existing =
                product.getItems().stream()
                        .collect(Collectors.toMap(Item::getId, i -> i));

        List<Item> updatedItems = new ArrayList<>();

        if(req.getItems()!=null){
            for(ItemRequest dto : req.getItems()){

                // UPDATE existing item
                if(dto.getId()!=null && existing.containsKey(dto.getId())){
                    Item item = existing.get(dto.getId());
                    item.setQuantity(dto.getQuantity());
                    updatedItems.add(item);
                }
                // CREATE new item
                else{
                    Item newItem = new Item();
                    newItem.setQuantity(dto.getQuantity());
                    newItem.setProduct(product);
                    updatedItems.add(newItem);
                }
            }
        }

        product.getItems().clear();
        product.getItems().addAll(updatedItems);

        return repo.save(product);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }

    public List<Item> getItems(Long productId){
        return itemRepo.findByProductId(productId);
    }
}
