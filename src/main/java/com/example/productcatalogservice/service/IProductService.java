package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dto.ProductDto;
import com.example.productcatalogservice.model.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);

    Product createProduct(ProductDto productDto);

    boolean deleteProductById(Long id);

    List<Product> getAllProducts();
}
