package com.supermarket.erp.repository;

import com.supermarket.erp.entity.GoodsReceivedNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GoodsReceivedNoteRepository extends JpaRepository<GoodsReceivedNote, Long> {
    boolean existsByGrnNumber(String grnNumber);
    Optional<GoodsReceivedNote> findByGrnNumber(String grnNumber);
}
