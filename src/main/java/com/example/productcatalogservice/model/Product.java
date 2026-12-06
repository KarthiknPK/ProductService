package com.example.productcatalogservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(indexes = @Index(name = "product_name",columnList = "name"))
public class Product extends BaseEntity {

    private String name;
    private double price;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String imageUrl;
    @ManyToOne(cascade= CascadeType.ALL)
    @JoinColumn(name="category_id")
    private Category category;

}
