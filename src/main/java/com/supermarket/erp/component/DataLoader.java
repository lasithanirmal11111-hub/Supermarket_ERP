package com.supermarket.erp.component;

import com.supermarket.erp.entity.Product;
import com.supermarket.erp.entity.Supplier;
import com.supermarket.erp.repository.ProductRepository;
import com.supermarket.erp.repository.SupplierRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;

    public DataLoader(ProductRepository productRepository, SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (supplierRepository.count() == 0) {
            Supplier s1 = new Supplier(null, "Fresh Farms", "John Doe", "john@freshfarms.com", "+1234567890", "123 Farm Lane", "Bank 123", "ACTIVE", null);
            Supplier s2 = new Supplier(null, "Global Imports", "Jane Smith", "jane@globalimports.com", "+0987654321", "456 Port Road", "Bank 456", "ACTIVE", null);
            supplierRepository.save(s1);
            supplierRepository.save(s2);

            Product p1 = new Product(null, "Organic Apples", "12345678", "Fruits", "Fresh Farms", "1kg", "Red", 2.00, 3.50, "ACTIVE", s1);
            Product p2 = new Product(null, "Whole Milk", "87654321", "Dairy", "Fresh Farms", "1L", "White", 1.00, 1.50, "ACTIVE", s1);
            Product p3 = new Product(null, "Imported Chocolate", "11223344", "Snacks", "ChocoCo", "100g", "Brown", 1.50, 2.50, "ACTIVE", s2);
            
            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);
        }
    }
}
