package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankingManagementSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(BankingManagementSystemApplication.class, args);
        System.out.println("===============================================");
        System.out.println("🏦 Banking Management System Started Successfully!");
        System.out.println("📱 Access Web Interface: http://localhost:8082");
        System.out.println("🔗 API Documentation: http://localhost:8082/api");
        System.out.println("===============================================");
    }
}

