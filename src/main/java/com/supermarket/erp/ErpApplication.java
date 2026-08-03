package com.supermarket.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Supermarket Chain ERP application.
 *
 * <p>This Spring Boot application demonstrates the MVC architecture with:
 * <ul>
 *   <li>Product Management – barcode-enabled CRUD</li>
 *   <li>Supplier Management – full CRUD with Product integration</li>
 * </ul>
 */
@SpringBootApplication
public class ErpApplication {

    public static void main(String[] args) {
        SpringApplication.run(ErpApplication.class, args);
    }
}
