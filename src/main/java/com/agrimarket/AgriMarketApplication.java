package com.agrimarket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the AgriMarket Spring Boot application.
 * This application provides REST APIs for an agricultural products e-commerce store.
 */
@SpringBootApplication
public class AgriMarketApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgriMarketApplication.class, args);
    }
}
