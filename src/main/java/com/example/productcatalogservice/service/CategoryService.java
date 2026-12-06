package com.example.productcatalogservice.service;

import com.example.productcatalogservice.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService implements ICategoryService{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Double getAvgPriceCategpory(String category) {
        return categoryRepository.findAvgPriceForCategory(category);
    }
}
