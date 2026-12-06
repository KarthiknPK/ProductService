package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dto.ProductDto;
import com.example.productcatalogservice.model.Category;
import com.example.productcatalogservice.model.Product;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class DummyProductService implements IProductService {
    private static final String PRODUCT_URL = "https://dummyjson.com/products/{id}";
    private static final String PRODUCTS_URL = "https://dummyjson.com/products?limit=0";

    private final RestTemplate restTemplate;

    public DummyProductService(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    @Override
    public Product getProductById(Long id) {
        try {
            DummyJsonProduct response = restTemplate.getForObject(
                    PRODUCT_URL, DummyJsonProduct.class, id);
            return response == null ? null : toProduct(response);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    @Override
    public Product createProduct(ProductDto productDto) {
        String category = productDto.getCategory() == null
                ? null
                : productDto.getCategory().getName();
        DummyJsonProduct response = restTemplate.postForObject(
                PRODUCTS_URL,
                new DummyJsonCreateProduct(
                        productDto.getName(),
                        productDto.getDescription(),
                        productDto.getPrice(),
                        category,
                        productDto.getImageUrl()),
                DummyJsonProduct.class);
        if (response == null) {
            throw new IllegalStateException("Product supplier returned an empty response after creation");
        }
        return toProduct(response);
    }

    @Override
    public boolean deleteProductById(Long id) {
        ResponseEntity<DummyJsonDeleteResponse> response = restTemplate.exchange(
                PRODUCT_URL, HttpMethod.DELETE, HttpEntity.EMPTY,
                DummyJsonDeleteResponse.class, id);
        return response.getStatusCode().is2xxSuccessful()
                && response.hasBody()
                && Boolean.TRUE.equals(response.getBody().isDeleted());
    }

    @Override
    public List<Product> getAllProducts() {
        DummyJsonProductList response = restTemplate.getForObject(
                PRODUCTS_URL, DummyJsonProductList.class);
        if (response == null || response.products() == null) {
            throw new IllegalStateException("Product supplier returned an empty product list");
        }
        return response.products().stream()
                .map(this::toProduct)
                .toList();
    }

    private Product toProduct(DummyJsonProduct dto) {
        Product product = new Product();
        product.setId(dto.id());
        product.setName(dto.title());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setImageUrl(dto.thumbnail());

        if (dto.category() != null) {
            Category category = new Category();
            category.setName(dto.category());
            product.setCategory(category);
        }
        return product;
    }

    private record DummyJsonProductList(List<DummyJsonProduct> products) {
    }

    private record DummyJsonProduct(
            Long id,
            String title,
            String description,
            Double price,
            String category,
            String thumbnail) {
    }

    private record DummyJsonCreateProduct(
            @JsonProperty("title") String title,
            String description,
            Double price,
            String category,
            String thumbnail) {
    }

    private record DummyJsonDeleteResponse(Boolean isDeleted) {
    }
}
