package com.example.productcatalogservice.service;

import com.example.productcatalogservice.model.Product;
import com.example.productcatalogservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
@Slf4j
public class StorageProductService implements IProductService{
    private ProductRepository productRepository;

    public StorageProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    @Override
    public Product getProductById(Long id) {
        log.info("Reading from our db"+id);
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
}
