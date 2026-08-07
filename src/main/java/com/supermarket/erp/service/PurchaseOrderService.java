package com.supermarket.erp.service;

import com.supermarket.erp.entity.PurchaseOrder;
import com.supermarket.erp.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PurchaseOrderService {
    
    private final PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrderService(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepository.findAll();
    }

    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid PO Id: " + id));
    }

    @Transactional
    public void savePurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrderRepository.save(purchaseOrder);
    }

    @Transactional
    public void deletePurchaseOrder(Long id) {
        PurchaseOrder purchaseOrder = getPurchaseOrderById(id);
        purchaseOrderRepository.delete(purchaseOrder);
    }

    public boolean existsByOrderNumber(String orderNumber) {
        return purchaseOrderRepository.existsByOrderNumber(orderNumber);
    }

    public boolean isOrderNumberUsedByOtherPO(String orderNumber, Long id) {
        return purchaseOrderRepository.findByOrderNumber(orderNumber)
                .map(po -> !po.getId().equals(id))
                .orElse(false);
    }
}
