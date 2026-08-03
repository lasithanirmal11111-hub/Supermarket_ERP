package com.supermarket.erp.controller;

import com.supermarket.erp.entity.Supplier;
import com.supermarket.erp.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public String listSuppliers(Model model) {
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "suppliers/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "suppliers/form";
    }

    @PostMapping("/add")
    public String addSupplier(@Valid @ModelAttribute("supplier") Supplier supplier,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        if (supplierService.existsByEmail(supplier.getEmail())) {
            result.rejectValue("email", "error.supplier", "Email is already registered.");
        }

        if (result.hasErrors()) {
            return "suppliers/form";
        }

        supplierService.saveSupplier(supplier);
        redirectAttributes.addFlashAttribute("successMessage", "Supplier added successfully!");
        return "redirect:/suppliers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Supplier supplier = supplierService.getSupplierById(id);
        model.addAttribute("supplier", supplier);
        return "suppliers/form";
    }

    @PostMapping("/edit/{id}")
    public String editSupplier(@PathVariable("id") Long id,
                               @Valid @ModelAttribute("supplier") Supplier supplier,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (supplierService.isEmailUsedByOtherSupplier(supplier.getEmail(), id)) {
            result.rejectValue("email", "error.supplier", "Email is already in use by another supplier.");
        }

        if (result.hasErrors()) {
            supplier.setId(id); // Keep ID for form submission URL
            return "suppliers/form";
        }

        supplier.setId(id);
        supplierService.saveSupplier(supplier);
        redirectAttributes.addFlashAttribute("successMessage", "Supplier updated successfully!");
        return "redirect:/suppliers";
    }

    @GetMapping("/delete/{id}")
    public String deleteSupplier(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            supplierService.deleteSupplier(id);
            redirectAttributes.addFlashAttribute("successMessage", "Supplier deleted successfully!");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting supplier.");
        }
        return "redirect:/suppliers";
    }
}
