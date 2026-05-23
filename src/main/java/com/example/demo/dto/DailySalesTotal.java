package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DailySalesTotal {

    private LocalDate date;
    private BigDecimal total;

    public DailySalesTotal(LocalDate date, BigDecimal total) {
        this.date = date;
        this.total = total;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
