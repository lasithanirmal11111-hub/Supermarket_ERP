package com.supermarket.erp.repository;

import com.supermarket.erp.entity.Product;
import com.supermarket.erp.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for {@link Product} entity.
 *
 * <p>Extends {@link JpaRepository} to provide standard CRUD operations.
 * Custom finder methods use Spring Data JPA's query-derivation convention.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Check whether a product with the given barcode already exists.
     * Used for uniqueness validation during create / update.
     *
     * @param barcode the barcode to check
     * @return true if a product with this barcode exists
     */
    boolean existsByBarcode(String barcode);

    /**
     * Find a product by its unique barcode.
     *
     * @param barcode the barcode to look up
     * @return an Optional containing the product if found
     */
    Optional<Product> findByBarcode(String barcode);

    /**
     * Retrieve all products belonging to a given supplier.
     * Used to count / list products before supplier deletion.
     *
     * @param supplier the supplier entity
     * @return list of products supplied by this supplier
     */
    List<Product> findBySupplier(Supplier supplier);

    /**
     * Count how many products are linked to a given supplier.
     *
     * @param supplier the supplier entity
     * @return count of associated products
     */
    long countBySupplier(Supplier supplier);
}
