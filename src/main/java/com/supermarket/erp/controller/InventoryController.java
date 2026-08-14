package com.supermarket.erp.controller;

import com.supermarket.erp.entity.Inventory;
import com.supermarket.erp.repository.InventoryRepository;
import com.supermarket.erp.repository.LocationRepository;
import com.supermarket.erp.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final LocationRepository locationRepository;

    public InventoryController(InventoryRepository inventoryRepository, ProductRepository productRepository, LocationRepository locationRepository) {
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public String listInventory(Model model) {
        model.addAttribute("inventories", inventoryRepository.findAll());
        return "inventory/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("inventory", new Inventory());
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("locations", locationRepository.findAll());
        return "inventory/form";
    }

    @PostMapping("/add")
    public String addInventory(@Valid @ModelAttribute("inventory") Inventory inventory, BindingResult result, 
                               RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("products", productRepository.findAll());
            model.addAttribute("locations", locationRepository.findAll());
            return "inventory/form";
        }
        inventoryRepository.save(inventory);
        redirectAttributes.addFlashAttribute("successMessage", "Inventory record saved successfully!");
        return "redirect:/inventory";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Inventory inventory = inventoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid inventory ID"));
        model.addAttribute("inventory", inventory);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("locations", locationRepository.findAll());
        return "inventory/form";
    }

    @PostMapping("/edit/{id}")
    public String editInventory(@PathVariable("id") Long id, @Valid @ModelAttribute("inventory") Inventory inventory, 
                                BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("products", productRepository.findAll());
            model.addAttribute("locations", locationRepository.findAll());
            return "inventory/form";
        }
        inventory.setId(id);
        inventoryRepository.save(inventory);
        redirectAttributes.addFlashAttribute("successMessage", "Inventory record updated successfully!");
        return "redirect:/inventory";
    }

    @GetMapping("/delete/{id}")
    public String deleteInventory(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        inventoryRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Inventory record deleted successfully!");
        return "redirect:/inventory";
    }
}
