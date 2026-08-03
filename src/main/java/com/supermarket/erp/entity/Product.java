package com.supermarket.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Product entity – represents a product in the supermarket chain ERP.
 *
 * <p>Each product has a unique barcode and belongs to a {@link Supplier}.
 * All fields are validated using Jakarta Bean Validation annotations.
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display name of the product. */
    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 150, message = "Name must be between 2 and 150 characters")
    @Column(nullable = false, length = 150)
    private String name;

    /**
     * Unique barcode (EAN-8, EAN-13, UPC-A, etc.).
     * The regex accepts common numeric barcode formats (8–14 digits).
     */
    @NotBlank(message = "Barcode is required")
    @Pattern(regexp = "^[0-9]{8,14}$",
             message = "Barcode must be 8–14 digits (EAN / UPC format)")
    @Column(nullable = false, unique = true, length = 20)
    private String barcode;

    /** Product category (e.g., Beverages, Dairy, Bakery). */
    @NotBlank(message = "Category is required")
    @Size(max = 80, message = "Category may not exceed 80 characters")
    @Column(nullable = false, length = 80)
    private String category;

    /** Selling price in local currency. */
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be a positive number")
    @Column(nullable = false)
    private Double price;

    /** Current stock quantity in units. */
    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity cannot be negative")
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    /**
     * The supplier who provides this product.
     * FetchType.LAZY avoids unnecessary joins; eagerly loaded when needed via service.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
}
