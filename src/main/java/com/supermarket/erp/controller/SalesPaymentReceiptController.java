package com.supermarket.erp.controller;

import com.supermarket.erp.entity.SalesPaymentReceipt;
import com.supermarket.erp.repository.SalesPaymentReceiptRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sales")
public class SalesPaymentReceiptController {

    private final SalesPaymentReceiptRepository salesRepository;

    public SalesPaymentReceiptController(SalesPaymentReceiptRepository salesRepository) {
        this.salesRepository = salesRepository;
    }

    @GetMapping
    public String listSales(Model model) {
        model.addAttribute("sales", salesRepository.findAll());
        return "sales/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("sale", new SalesPaymentReceipt());
        return "sales/form";
    }

    @PostMapping("/add")
    public String addSale(@Valid @ModelAttribute("sale") SalesPaymentReceipt sale, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "sales/form";
        }
        salesRepository.save(sale);
        redirectAttributes.addFlashAttribute("successMessage", "Sales receipt saved successfully!");
        return "redirect:/sales";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        SalesPaymentReceipt sale = salesRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid sale ID"));
        model.addAttribute("sale", sale);
        return "sales/form";
    }

    @PostMapping("/edit/{id}")
    public String editSale(@PathVariable("id") Long id, @Valid @ModelAttribute("sale") SalesPaymentReceipt sale, 
                           BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "sales/form";
        }
        sale.setId(id);
        salesRepository.save(sale);
        redirectAttributes.addFlashAttribute("successMessage", "Sales receipt updated successfully!");
        return "redirect:/sales";
    }

    @GetMapping("/delete/{id}")
    public String deleteSale(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        salesRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Sales receipt deleted successfully!");
        return "redirect:/sales";
    }
}
