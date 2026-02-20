package com.example.ProductCRUD.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class ProductRequest {

    @NotBlank
    private String productName;

    @NotBlank
    private String createdBy;

    private List<ItemRequest> items;
}
