package com.supermarket.erp.controller;

import com.supermarket.erp.entity.GoodsReceivedNote;
import com.supermarket.erp.service.GoodsReceivedNoteService;
import com.supermarket.erp.service.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/grn")
public class GoodsReceivedNoteController {

    private final GoodsReceivedNoteService grnService;
    private final PurchaseOrderService purchaseOrderService;

    public GoodsReceivedNoteController(GoodsReceivedNoteService grnService, PurchaseOrderService purchaseOrderService) {
        this.grnService = grnService;
        this.purchaseOrderService = purchaseOrderService;
    }

    @GetMapping
    public String listGrns(Model model) {
        model.addAttribute("grns", grnService.getAllGrns());
        return "grn/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("grn", new GoodsReceivedNote());
        model.addAttribute("purchaseOrders", purchaseOrderService.getAllPurchaseOrders());
        return "grn/form";
    }

    @PostMapping("/add")
    public String addGrn(@Valid @ModelAttribute("grn") GoodsReceivedNote grn,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (grnService.existsByGrnNumber(grn.getGrnNumber())) {
            result.rejectValue("grnNumber", "error.grn", "GRN Number is already registered.");
        }

        if (result.hasErrors()) {
            model.addAttribute("purchaseOrders", purchaseOrderService.getAllPurchaseOrders());
            return "grn/form";
        }

        grnService.saveGrn(grn);
        redirectAttributes.addFlashAttribute("successMessage", "GRN added successfully!");
        return "redirect:/grn";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        GoodsReceivedNote grn = grnService.getGrnById(id);
        model.addAttribute("grn", grn);
        model.addAttribute("purchaseOrders", purchaseOrderService.getAllPurchaseOrders());
        return "grn/form";
    }

    @PostMapping("/edit/{id}")
    public String editGrn(@PathVariable("id") Long id,
                          @Valid @ModelAttribute("grn") GoodsReceivedNote grn,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (grnService.isGrnNumberUsedByOtherGrn(grn.getGrnNumber(), id)) {
            result.rejectValue("grnNumber", "error.grn", "GRN Number is already in use.");
        }

        if (result.hasErrors()) {
            grn.setId(id);
            model.addAttribute("purchaseOrders", purchaseOrderService.getAllPurchaseOrders());
            return "grn/form";
        }

        grn.setId(id);
        grnService.saveGrn(grn);
        redirectAttributes.addFlashAttribute("successMessage", "GRN updated successfully!");
        return "redirect:/grn";
    }

    @GetMapping("/delete/{id}")
    public String deleteGrn(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            grnService.deleteGrn(id);
            redirectAttributes.addFlashAttribute("successMessage", "GRN deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting GRN.");
        }
        return "redirect:/grn";
    }
}
