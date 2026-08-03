package com.supermarket.erp.service;

import com.supermarket.erp.entity.Supplier;
import com.supermarket.erp.repository.ProductRepository;
import com.supermarket.erp.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for Supplier management.
 * Contains business logic and orchestrates calls to repositories.
 */
@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    public SupplierService(SupplierRepository supplierRepository, ProductRepository productRepository) {
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }

    /**
     * Retrieve all suppliers.
     */
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    /**
     * Get a supplier by ID.
     */
    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid supplier Id: " + id));
    }

    /**
     * Save or update a supplier.
     */
    @Transactional
    public void saveSupplier(Supplier supplier) {
        supplierRepository.save(supplier);
    }

    /**
     * Delete a supplier by ID.
     * Prevents deletion if the supplier has associated products.
     */
    @Transactional
    public void deleteSupplier(Long id) {
        Supplier supplier = getSupplierById(id);
        long productCount = productRepository.countBySupplier(supplier);
        
        if (productCount > 0) {
            throw new IllegalStateException("Cannot delete supplier with associated products.");
        }
        
        supplierRepository.delete(supplier);
    }

    /**
     * Check if a supplier exists by email.
     */
    public boolean existsByEmail(String email) {
        return supplierRepository.existsByEmail(email);
    }

    /**
     * Check if an email is already used by a different supplier.
     */
    public boolean isEmailUsedByOtherSupplier(String email, Long supplierId) {
        return supplierRepository.findByEmail(email)
                .map(supplier -> !supplier.getId().equals(supplierId))
                .orElse(false);
    }
}
