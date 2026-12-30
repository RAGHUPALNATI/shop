package com.raghu.shop.controller;


import com.raghu.shop.entity.Product;
import com.raghu.shop.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }


    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,@RequestBody  Product product){
        return productService.updateProduct(id,product);
    }


    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id){
        return productService.findById(id);
    }
    @GetMapping("/allproducts")
    public List<Product> findAllProducts(){
        return productService.findAll();
    }


}
