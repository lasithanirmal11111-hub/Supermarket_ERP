package com.supermarket.erp.repository;

import com.supermarket.erp.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    boolean existsByOrderNumber(String orderNumber);
    Optional<PurchaseOrder> findByOrderNumber(String orderNumber);
}
