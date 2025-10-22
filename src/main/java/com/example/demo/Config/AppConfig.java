package com.example.demo.Config;

import org.example.sortingapi.service.SortingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {


    @Bean
    public SortingService sortingService() {
        return new SortingService();
    }
}