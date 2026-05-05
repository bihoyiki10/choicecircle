package com.choicecircle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChoiceCircleApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChoiceCircleApplication.class, args);
        System.out.println("========================================");
        System.out.println("=== Choice Circle System Started ===");
        System.out.println("========================================");
        System.out.println("System is running successfully!");
        System.out.println("Open browser: http://localhost:8080");
        System.out.println("========================================");
    
}}