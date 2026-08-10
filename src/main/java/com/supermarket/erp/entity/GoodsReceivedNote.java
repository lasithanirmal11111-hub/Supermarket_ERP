package com.supermarket.erp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

/**
 * Goods Received Note (GRN) entity – represents the receipt of goods against a PO.
 */
@Entity
@Table(name = "goods_received_notes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class GoodsReceivedNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "GRN Number is required")
    @Column(name = "grn_number", nullable = false, unique = true, length = 50)
    private String grnNumber;

    @NotNull(message = "Received Date is required")
    @Column(name = "received_date", nullable = false)
    private LocalDate receivedDate;

    @NotNull(message = "Purchase Order is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_order_id", nullable = false)
    private PurchaseOrder purchaseOrder;

    @NotBlank(message = "Status is required")
    @Column(nullable = false, length = 20)
    private String status;

    @Size(max = 255, message = "Remarks may not exceed 255 characters")
    @Column(length = 255)
    private String remarks;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "received_by")
    private User receivedBy;

    @OneToMany(mappedBy = "goodsReceivedNote", cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<GoodsReceiptItem> items = new java.util.ArrayList<>();
}
