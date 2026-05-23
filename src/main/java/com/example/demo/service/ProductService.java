package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class ProductService {


    private static final Logger log = LoggerFactory.getLogger(ProductService.class);
    private final ProductRepository productRepository;
    private final ConcurrentHashMap<Long, ReentrantLock> productLocks = new ConcurrentHashMap<>();

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted", e);
        }

        return productRepository.save(product);
    }
    
    public List<Product> sendProductsReport() {
        return productRepository.findAll();
    }

    
    public Product editProduct(Long id, Product updatedProduct){
        ReentrantLock lock = productLocks.computeIfAbsent(id, key -> new ReentrantLock());

        //log.info("editProduct waiting for lock on id={}", id);
        lock.lock();
        try {
            //log.info("editProduct acquired lock on id={}", id);
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

          
           
            product.setName(updatedProduct.getName());
            product.setStock(updatedProduct.getStock());

             try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Thread interrupted", e);
            }

            productRepository.save(product);

        
            return product;

        } finally {
            lock.unlock();
        }
    }

     public Product NullifyProduct(Long id, Product updatedProduct){
        ReentrantLock lock = productLocks.computeIfAbsent(id, key -> new ReentrantLock());

        //log.info("NullifyProduct waiting for lock on id={}", id);
        lock.lock();
        try {
            //log.info("NullifyProduct acquired lock on id={}", id);
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

          
         
            product.setName(updatedProduct.getName());
            product.setStock((long)0);
            productRepository.save(product);

        
            return product;

        } finally {
            lock.unlock();
        }
    }

      public Product NullifyProduct2(Long id, Product updatedProduct){
        ReentrantLock lock = productLocks.computeIfAbsent(id, key -> new ReentrantLock());

        //log.info("NullifyProduct waiting for lock on id={}", id);
        try {
            //log.info("NullifyProduct acquired lock on id={}", id);
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

          
         
            product.setName(updatedProduct.getName());
            product.setStock((long)0);
            productRepository.save(product);

        
            return product;

        } finally {
        
        }
    }
}
