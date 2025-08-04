package com.techie.microservices.product.controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.techie.microservices.product.model.Product;
import com.techie.microservices.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @PostMapping
    public Product createProduct(@RequestBody Product product)
    {
        productRepository.save(product);
        System.out.println(product.getId()+" "+product.getName()+" "+product.getDescription()+" "+product.getPrice());
        return product;
    }

    @GetMapping
    public List<Product> getAllProduct()
    {
        return this.productRepository.findAll();
    }
}
