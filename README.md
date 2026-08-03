# Supermarket Chain ERP System

A robust Enterprise Resource Planning (ERP) web application developed using **Spring Boot** and **Spring MVC Architecture**. This system was built to manage operations for a supermarket chain, focusing on maintaining an accurate inventory of products and tracking their respective suppliers.

## Features

*   **Supplier Management Module:**
    *   Create, Read, Update, and Delete (CRUD) operations for supermarket suppliers.
    *   Maintains supplier details including company name, contact person, email, phone, and physical address.
    *   *Constraint:* Prevents deletion of a supplier if they are currently linked to active products in the system.
*   **Product Management Module:**
    *   Full CRUD operations for supermarket products.
    *   Integrated with the Supplier module (Many-to-One relationship) allowing each product to be assigned to a specific supplier.
    *   Tracks stock quantities, prices, categories, and unique barcodes (EAN/UPC).
*   **Data Validation:**
    *   Strict backend input validation using Jakarta Bean Validation (JSR-380) to ensure data integrity (e.g., valid email formatting, correct phone number patterns, unique barcodes).
*   **Modern UI:**
    *   Responsive and user-friendly interface built with **Bootstrap 5** and Thymeleaf templates.

## Technologies Used
*   **Backend:** Java 17, Spring Boot 3.x, Spring Web MVC
*   **Database:** MySQL, Spring Data JPA, Hibernate
*   **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5, Bootstrap Icons
*   **Build Tool:** Maven

## Setup & Installation

1.  **Database Configuration:**
    *   Ensure MySQL is installed and running (e.g., via XAMPP).
    *   Create a database named `supermarket_erp`.
    *   Verify the database credentials in `src/main/resources/application.properties`.

2.  **Running the Application:**
    *   Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, VS Code).
    *   Run `ErpApplication.java` or execute the Maven command: `mvn spring-boot:run`.
    *   Access the application at `http://localhost:8080`.

---
*Developed as part of the Enterprise Application Development - Assignment 02 module.*
