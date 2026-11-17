package com.example.productcatalogservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product extends BaseEntity {

    private String name;
    private double price;
    private String Description;
    private String imageUrl;
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

}
