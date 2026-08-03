package com.supermarket.erp.repository;

import com.supermarket.erp.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for {@link Supplier} entity.
 *
 * <p>Extends {@link JpaRepository} to inherit standard CRUD operations
 * (save, findById, findAll, deleteById, count, etc.) via Spring Data JPA.
 */
@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    /**
     * Check whether a supplier with the given email already exists.
     * Used for uniqueness validation during create / update.
     *
     * @param email the email address to check
     * @return true if a supplier with this email exists
     */
    boolean existsByEmail(String email);

    /**
     * Find a supplier by email (for duplicate-check during update).
     *
     * @param email the email to look up
     * @return an Optional containing the supplier if found
     */
    Optional<Supplier> findByEmail(String email);
}
