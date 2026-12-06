package com.example.productcatalogservice.controller;

import com.example.productcatalogservice.dto.CategoryDto;
import com.example.productcatalogservice.dto.ProductDto;
import com.example.productcatalogservice.model.Product;
import com.example.productcatalogservice.service.IProductService;
import com.example.productcatalogservice.service.PitchService;
import com.example.productcatalogservice.service.ProductImportService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {


    private IProductService storageService;
    private final PitchService pitchService;
    private final IProductService supplierService;
    private final ProductImportService productImportService;


    public ProductController (IProductService productService, PitchService pitchService,
                              @Qualifier("dummyProductService") IProductService supplierService,
                              ProductImportService productImportService) {
        this.storageService=productService;
        this.pitchService = pitchService;
        this.supplierService = supplierService;
        this.productImportService = productImportService;
    }

    List<Product> getProducts(){
        return List.of();
    }

    @GetMapping("/{id}")
    ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long id){
        Product product=storageService.getProductById(id);
//        Product product=supplierService.getProductById(id);

        return new ResponseEntity<>(from(product), HttpStatus.OK);
    }
    private ProductDto from(Product product){
        ProductDto productDto=new ProductDto();
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setDescription(product.getDescription());

        CategoryDto categoryDto=new CategoryDto();
        categoryDto.setName(product.getCategory().getName());
        categoryDto.setId(product.getCategory().getId());
        categoryDto.setDescription(product.getCategory().getDescription());
        productDto.setCategory(categoryDto);
        return productDto;
    }

    @PostMapping
    ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto){
        Product product=storageService.createProduct(productDto);
        return new ResponseEntity<>(from(product),HttpStatus.CREATED);
    }

    @PostMapping("/import")
    ResponseEntity<Integer> importProducts(){
        int imported = productImportService.importProducts();
        return new ResponseEntity<>(imported, HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean isDeleted=storageService.deleteProductById(id);
        if(isDeleted)return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
