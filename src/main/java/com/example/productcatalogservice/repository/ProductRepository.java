package com.example.productcatalogservice.repository;

import com.example.productcatalogservice.model.Product;
import com.example.productcatalogservice.model.enums.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByIdAndState(Long id, State state);
}
