package com.supermarket.erp.controller;

import com.supermarket.erp.entity.Location;
import com.supermarket.erp.repository.LocationRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/locations")
public class LocationController {

    private final LocationRepository locationRepository;

    public LocationController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public String listLocations(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        return "locations/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("location", new Location());
        return "locations/form";
    }

    @PostMapping("/add")
    public String addLocation(@Valid @ModelAttribute("location") Location location, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "locations/form";
        }
        locationRepository.save(location);
        redirectAttributes.addFlashAttribute("successMessage", "Location saved successfully!");
        return "redirect:/locations";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Location location = locationRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid location ID"));
        model.addAttribute("location", location);
        return "locations/form";
    }

    @PostMapping("/edit/{id}")
    public String editLocation(@PathVariable("id") Long id, @Valid @ModelAttribute("location") Location location, 
                               BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "locations/form";
        }
        location.setId(id);
        locationRepository.save(location);
        redirectAttributes.addFlashAttribute("successMessage", "Location updated successfully!");
        return "redirect:/locations";
    }

    @GetMapping("/delete/{id}")
    public String deleteLocation(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        locationRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Location deleted successfully!");
        return "redirect:/locations";
    }
}
