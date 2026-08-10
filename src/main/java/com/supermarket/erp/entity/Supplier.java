package com.supermarket.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Supplier entity – represents a product supplier in the supermarket chain ERP.
 *
 * <p>A supplier can supply many products (OneToMany relationship).
 * All fields are validated using Jakarta Bean Validation annotations.
 */
@Entity
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "products")  // avoid circular toString
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Full legal / business name of the supplier. */
    @NotBlank(message = "Supplier name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    /** Primary contact person at the supplier company. */
    @NotBlank(message = "Contact person name is required")
    @Size(min = 2, max = 100, message = "Contact person must be between 2 and 100 characters")
    @Column(name = "contact_person", nullable = false, length = 100)
    private String contactPerson;

    /** Business email address. */
    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    /** Primary phone number (10–15 digits, optional + prefix). */
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$",
             message = "Phone must be 10–15 digits, optionally starting with +")
    @Column(nullable = false, length = 20)
    private String phone;

    /** Physical / mailing address. */
    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 255, message = "Address must be between 5 and 255 characters")
    @Column(nullable = false, length = 255)
    private String address;

    @Column(name = "bank_details")
    private String bankDetails;

    @Column(length = 20)
    private String status;

    /**
     * Products supplied by this supplier.
     * mappedBy = "supplier" refers to the {@code supplier} field in {@link Product}.
     * CascadeType.MERGE so updating the supplier cascades; REMOVE is intentionally omitted
     * so deleting a supplier with existing products is blocked by the service layer.
     */
    @OneToMany(mappedBy = "supplier", cascade = {CascadeType.PERSIST, CascadeType.MERGE},
               fetch = FetchType.LAZY)
    private List<Product> products = new ArrayList<>();
}
