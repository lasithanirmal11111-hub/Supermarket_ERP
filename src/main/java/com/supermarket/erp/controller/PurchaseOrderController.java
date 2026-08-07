package com.supermarket.erp.controller;

import com.supermarket.erp.entity.PurchaseOrder;
import com.supermarket.erp.service.PurchaseOrderService;
import com.supermarket.erp.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;
    private final SupplierService supplierService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService, SupplierService supplierService) {
        this.purchaseOrderService = purchaseOrderService;
        this.supplierService = supplierService;
    }

    @GetMapping
    public String listPurchaseOrders(Model model) {
        model.addAttribute("purchaseOrders", purchaseOrderService.getAllPurchaseOrders());
        return "purchase-orders/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("purchaseOrder", new PurchaseOrder());
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "purchase-orders/form";
    }

    @PostMapping("/add")
    public String addPurchaseOrder(@Valid @ModelAttribute("purchaseOrder") PurchaseOrder purchaseOrder,
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (purchaseOrderService.existsByOrderNumber(purchaseOrder.getOrderNumber())) {
            result.rejectValue("orderNumber", "error.purchaseOrder", "PO Number is already registered.");
        }

        if (result.hasErrors()) {
            model.addAttribute("suppliers", supplierService.getAllSuppliers());
            return "purchase-orders/form";
        }

        purchaseOrderService.savePurchaseOrder(purchaseOrder);
        redirectAttributes.addFlashAttribute("successMessage", "Purchase Order added successfully!");
        return "redirect:/purchase-orders";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        PurchaseOrder purchaseOrder = purchaseOrderService.getPurchaseOrderById(id);
        model.addAttribute("purchaseOrder", purchaseOrder);
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "purchase-orders/form";
    }

    @PostMapping("/edit/{id}")
    public String editPurchaseOrder(@PathVariable("id") Long id,
                                    @Valid @ModelAttribute("purchaseOrder") PurchaseOrder purchaseOrder,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (purchaseOrderService.isOrderNumberUsedByOtherPO(purchaseOrder.getOrderNumber(), id)) {
            result.rejectValue("orderNumber", "error.purchaseOrder", "PO Number is already in use by another order.");
        }

        if (result.hasErrors()) {
            purchaseOrder.setId(id);
            model.addAttribute("suppliers", supplierService.getAllSuppliers());
            return "purchase-orders/form";
        }

        purchaseOrder.setId(id);
        purchaseOrderService.savePurchaseOrder(purchaseOrder);
        redirectAttributes.addFlashAttribute("successMessage", "Purchase Order updated successfully!");
        return "redirect:/purchase-orders";
    }

    @GetMapping("/delete/{id}")
    public String deletePurchaseOrder(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            purchaseOrderService.deletePurchaseOrder(id);
            redirectAttributes.addFlashAttribute("successMessage", "Purchase Order deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting PO. It might be linked to a GRN.");
        }
        return "redirect:/purchase-orders";
    }
}
