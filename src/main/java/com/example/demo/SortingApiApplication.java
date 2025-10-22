package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SortingApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SortingApiApplication.class, args);
        System.out.println("Sorting API is running on http://localhost:8287");
    }
}