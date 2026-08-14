package com.supermarket.erp.controller;

import com.supermarket.erp.repository.GoodsReceivedNoteRepository;
import com.supermarket.erp.repository.ProductRepository;
import com.supermarket.erp.repository.PurchaseOrderRepository;
import com.supermarket.erp.repository.SupplierRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final GoodsReceivedNoteRepository grnRepository;

    public HomeController(ProductRepository productRepository, SupplierRepository supplierRepository,
                          PurchaseOrderRepository purchaseOrderRepository, GoodsReceivedNoteRepository grnRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.grnRepository = grnRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("productCount", productRepository.count());
        model.addAttribute("supplierCount", supplierRepository.count());
        model.addAttribute("poCount", purchaseOrderRepository.count());
        model.addAttribute("grnCount", grnRepository.count());
        return "index";
    }
}
