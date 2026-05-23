package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {

    public List<String> runSimpleThreads() {
        return List.of(
                "Running on " + Thread.currentThread().getName()
        );
    }
}
