package com.supermarket.erp.repository;

import com.supermarket.erp.entity.SalesReceiptItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesReceiptItemRepository extends JpaRepository<SalesReceiptItem, Long> {
}
