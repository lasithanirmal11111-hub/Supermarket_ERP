package com.supermarket.erp.repository;

import com.supermarket.erp.entity.SalesPaymentReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesPaymentReceiptRepository extends JpaRepository<SalesPaymentReceipt, Long> {
}
