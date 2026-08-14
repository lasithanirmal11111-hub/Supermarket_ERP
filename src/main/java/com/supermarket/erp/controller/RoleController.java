package com.supermarket.erp.controller;

import com.supermarket.erp.entity.Role;
import com.supermarket.erp.repository.RoleRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
public class RoleController {

    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public String listRoles(Model model) {
        model.addAttribute("roles", roleRepository.findAll());
        return "roles/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("role", new Role());
        return "roles/form";
    }

    @PostMapping("/add")
    public String addRole(@Valid @ModelAttribute("role") Role role, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "roles/form";
        }
        roleRepository.save(role);
        redirectAttributes.addFlashAttribute("successMessage", "Role saved successfully!");
        return "redirect:/roles";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid role ID"));
        model.addAttribute("role", role);
        return "roles/form";
    }

    @PostMapping("/edit/{id}")
    public String editRole(@PathVariable("id") Long id, @Valid @ModelAttribute("role") Role role, 
                           BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "roles/form";
        }
        role.setId(id);
        roleRepository.save(role);
        redirectAttributes.addFlashAttribute("successMessage", "Role updated successfully!");
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String deleteRole(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        roleRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Role deleted successfully!");
        return "redirect:/roles";
    }
}
