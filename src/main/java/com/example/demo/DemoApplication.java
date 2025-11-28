package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("✓ Ecommerce Application Started Successfully!");
        System.out.println("✓ API Base URL: http://localhost:8080/api/products");
        System.out.println("✓ H2 Console: http://localhost:8080/h2-console");
    }
}