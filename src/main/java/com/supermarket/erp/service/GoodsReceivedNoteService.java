package com.supermarket.erp.service;

import com.supermarket.erp.entity.GoodsReceivedNote;
import com.supermarket.erp.repository.GoodsReceivedNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GoodsReceivedNoteService {

    private final GoodsReceivedNoteRepository grnRepository;

    public GoodsReceivedNoteService(GoodsReceivedNoteRepository grnRepository) {
        this.grnRepository = grnRepository;
    }

    public List<GoodsReceivedNote> getAllGrns() {
        return grnRepository.findAll();
    }

    public GoodsReceivedNote getGrnById(Long id) {
        return grnRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid GRN Id: " + id));
    }

    @Transactional
    public void saveGrn(GoodsReceivedNote grn) {
        grnRepository.save(grn);
    }

    @Transactional
    public void deleteGrn(Long id) {
        GoodsReceivedNote grn = getGrnById(id);
        grnRepository.delete(grn);
    }

    public boolean existsByGrnNumber(String grnNumber) {
        return grnRepository.existsByGrnNumber(grnNumber);
    }

    public boolean isGrnNumberUsedByOtherGrn(String grnNumber, Long id) {
        return grnRepository.findByGrnNumber(grnNumber)
                .map(grn -> !grn.getId().equals(id))
                .orElse(false);
    }
}
