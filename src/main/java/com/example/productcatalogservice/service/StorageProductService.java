package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dto.ProductDto;
import com.example.productcatalogservice.model.Category;
import com.example.productcatalogservice.model.Product;
import com.example.productcatalogservice.model.enums.State;
import com.example.productcatalogservice.repository.CategoryRepository;
import com.example.productcatalogservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Primary
@Slf4j
public class StorageProductService implements IProductService{
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public StorageProductService(ProductRepository productRepository,CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
        this.productRepository=productRepository;
    }
    @Override
    public Product getProductById(Long id) {
        log.info("Reading from our db"+id);
        return productRepository.findByIdAndState(id,State.ACTIVE).orElse(null);
    }

    @Override
    public Product createProduct(ProductDto productDto) {
        Product product=from(productDto);
        product.setCreatedAt(new Date());
        product.setLastUpdatedAt(new Date());
        product.setState(State.ACTIVE);
        return productRepository.save(product);
    }

    @Override
    public boolean deleteProductById(Long id) {
        Optional<Product> product = productRepository.findByIdAndState(id, State.ACTIVE);
        if (product.isEmpty()) {
            return false;
        }

        Product activeProduct = product.get();
        activeProduct.setState(State.INACTIVE);
        activeProduct.setLastUpdatedAt(new Date());
        productRepository.save(activeProduct);
        return true;
    }

    private Category findOrCreateCategory(Category category) {
        if (category == null) {
            return null;
        }

        Optional<Category> existing = categoryRepository.findByName(category.getName());
        if (existing.isPresent()) {
            return existing.get();
        }

        Date now = new Date();
        category.setId(null);
        category.setCreatedAt(now);
        category.setLastUpdatedAt(now);
        return category;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setDescription(productDto.getDescription());

        if (productDto.getCategory() != null) {
            Category category = new Category();
            category.setName(productDto.getCategory().getName());
            category.setDescription(productDto.getCategory().getDescription());
            product.setCategory(findOrCreateCategory(category));
        }

        return product;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
}
