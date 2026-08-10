package com.supermarket.erp.service;

import com.supermarket.erp.entity.Product;
import com.supermarket.erp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for Product management.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Retrieve all products.
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get a product by ID.
     */
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id: " + id));
    }

    /**
     * Save or update a product.
     */
    @Transactional
    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    /**
     * Delete a product by ID.
     */
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    /**
     * Check if a barcode exists.
     */
    public boolean existsByBarcode(String barcode) {
        return productRepository.existsByBarcode(barcode);
    }

    /**
     * Get product by barcode.
     */
    public java.util.Optional<Product> getProductByBarcode(String barcode) {
        return productRepository.findByBarcode(barcode);
    }

    /**
     * Check if a barcode is used by a different product.
     */
    public boolean isBarcodeUsedByOtherProduct(String barcode, Long productId) {
        return productRepository.findByBarcode(barcode)
                .map(product -> !product.getId().equals(productId))
                .orElse(false);
    }
}
