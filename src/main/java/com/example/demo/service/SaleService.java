package com.example.demo.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.concurrent.CompletableFuture;

import com.example.demo.entity.DailySalesSummary;
import com.example.demo.entity.Product;
import com.example.demo.entity.Sale;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.SaleRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import com.example.demo.entity.DailySalesSummary;
import com.example.demo.repository.DailySalesSummaryRepository;


@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final DailySalesSummaryRepository summaryRepository;

    public SaleService(SaleRepository saleRepository, ProductRepository productRepository, DailySalesSummaryRepository summaryRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.summaryRepository = summaryRepository;
    }

    
    public Sale registerSale(Long productId, BigDecimal price) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        Sale sale = new Sale(product, price);
        return saleRepository.save(sale);
    }

    @Async
    public CompletableFuture<List <Sale>> getSalesToday(){
        List<Sale> todaysSales = new ArrayList<Sale>();
        for(Sale sale:saleRepository.findAll()){
            if(sale.getCreatedAt().toLocalDate().equals(LocalDate.now()))
                todaysSales.add(sale);
        }
        return CompletableFuture.completedFuture(todaysSales);

    }

    public Map<LocalDate, BigDecimal> getDailySalesTotals() {
        Map<LocalDate, BigDecimal> totals = new LinkedHashMap<>();

        for (Sale sale : saleRepository.findAll()) {
            LocalDate date = sale.getCreatedAt().toLocalDate();
            BigDecimal currentTotal = totals.getOrDefault(date, BigDecimal.ZERO);

            totals.put(date, currentTotal.add(sale.getPrice()));
        }

        return totals;
    }


@Scheduled(cron = "0 43 12 * * *")
public void calculateDailyTotals() {

    Map<LocalDate, BigDecimal> totals = new LinkedHashMap<>();

    int page = 0;
    int size = 5;

    Page<Sale> salesPage;

    do {

        Pageable pageable = PageRequest.of(page, size);
        salesPage = saleRepository.findAll(pageable);

        for (Sale sale : salesPage.getContent()) {

            LocalDate date = sale.getCreatedAt().toLocalDate();

            BigDecimal current =
                    totals.getOrDefault(date, BigDecimal.ZERO);

            totals.put(date, current.add(sale.getPrice()));
        }

        page++;

    } while (salesPage.hasNext());

    for (Map.Entry<LocalDate, BigDecimal> entry : totals.entrySet()) {

        DailySalesSummary existing =
                summaryRepository.findByDate(entry.getKey());

        if (existing == null) {
            summaryRepository.save(
                    new DailySalesSummary(entry.getKey(), entry.getValue())
            );
        } else {
            existing.setTotalAmount(entry.getValue());
            summaryRepository.save(existing);
        }
    }
}
}

