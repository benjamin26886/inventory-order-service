package com.nicholas.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Inventory & Order Management Spring Boot service.
 *
 * Junior Developer Note:
 * {@code @SpringBootApplication} combines {@code @Configuration},
 * {@code @EnableAutoConfiguration}, and {@code @ComponentScan}, scanning
 * {@code com.nicholas.inventory} for our Layered MVC components
 * ({@code controller}, {@code service}, {@code repository}, {@code model}).
 */
@SpringBootApplication
public class InventoryOrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryOrderServiceApplication.class, args);
    }
}
