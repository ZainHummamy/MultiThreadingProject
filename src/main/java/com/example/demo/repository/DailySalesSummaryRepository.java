package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import com.example.demo.entity.DailySalesSummary;

public interface DailySalesSummaryRepository
        extends JpaRepository<DailySalesSummary, Long> {

    DailySalesSummary findByDate(LocalDate date);
}