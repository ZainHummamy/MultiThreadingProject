package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService userService) {
        this.productService = userService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }


    @PutMapping("/edit/{id}")
    public Product editProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.editProduct(id, product);
    }

    @PutMapping("/null/{id}")
    public Product NullifyProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.NullifyProduct(id, product);
    }

     @PutMapping("/null2/{id}")
    public Product NullifyProduct2(@PathVariable Long id, @RequestBody Product product){
        return productService.NullifyProduct2(id, product);
    }


    


}
