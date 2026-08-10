package com.supermarket.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private SalesPaymentReceipt invoice;

    @NotNull
    @Column(nullable = false)
    private Double payment;

    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    @NotNull
    @Column(nullable = false)
    private Double amount;
}
