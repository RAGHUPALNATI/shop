package com.raghu.shop.service;

import com.raghu.shop.entity.Product;
import com.raghu.shop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }


    public Product updateProduct(Long id,Product product){
        Product existing=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found with id: "+id));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        return productRepository.save(existing);
    }



    public List<Product> findAll(){
        return productRepository.findAll();
    }


    public Product findById(Long id){
        return productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found!"+id));
    }

}
