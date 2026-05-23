package com.example.demo.controller;

import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.CompletableFuture;
import com.example.demo.dto.DailySalesTotal;
import com.example.demo.entity.Product;
import com.example.demo.entity.Sale;
import com.example.demo.service.SaleService;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }


      @PostMapping("/register")
    public ResponseEntity<Sale> registerSale(
            @RequestParam Long productId,
            @RequestParam BigDecimal price) {

        Sale sale = saleService.registerSale(productId, price);
        return ResponseEntity.ok(sale);
    }

    @GetMapping("/daily-totals")
    public Map <LocalDate, BigDecimal> getDailySalesTotals() {
        return saleService.getDailySalesTotals();
    }

     @GetMapping("/todays-sales")
    public CompletableFuture<List <Sale>> getTodaysSales() {
        return saleService.getSalesToday();
    }
}
