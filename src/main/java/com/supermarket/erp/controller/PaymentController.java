package com.supermarket.erp.controller;

import com.supermarket.erp.entity.Payment;
import com.supermarket.erp.repository.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public String listPayments(Model model) {
        model.addAttribute("payments", paymentRepository.findAll());
        return "payments/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("payment", new Payment());
        return "payments/form";
    }

    @PostMapping("/add")
    public String addPayment(@Valid @ModelAttribute("payment") Payment payment, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "payments/form";
        }
        paymentRepository.save(payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment saved successfully!");
        return "redirect:/payments";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid payment ID"));
        model.addAttribute("payment", payment);
        return "payments/form";
    }

    @PostMapping("/edit/{id}")
    public String editPayment(@PathVariable("id") Long id, @Valid @ModelAttribute("payment") Payment payment, 
                              BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "payments/form";
        }
        payment.setId(id);
        paymentRepository.save(payment);
        redirectAttributes.addFlashAttribute("successMessage", "Payment updated successfully!");
        return "redirect:/payments";
    }

    @GetMapping("/delete/{id}")
    public String deletePayment(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        paymentRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Payment deleted successfully!");
        return "redirect:/payments";
    }
}
