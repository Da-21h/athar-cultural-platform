package com.athar.controller;

import com.athar.entity.Destination;
import com.athar.service.DestinationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DestinationService destinationService;

    public AdminController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("destinations", destinationService.getAllDestinations());
        return "admin/dashboard";
    }

    @GetMapping("/destinations/new")
    public String newDestinationForm(Model model) {
        model.addAttribute("destination", new Destination());
        return "admin/destination-form";
    }

    @GetMapping("/destinations/edit/{id}")
    public String editDestinationForm(@PathVariable Long id, Model model) {
        model.addAttribute("destination", destinationService.getDestinationById(id));
        return "admin/destination-form";
    }

    @PostMapping("/destinations/save")
    public String saveDestination(@ModelAttribute Destination destination, Model model) {
        if (destination.getName() == null || destination.getName().isBlank()
                || destination.getCategory() == null || destination.getCategory().isBlank()
                || destination.getLocation() == null || destination.getLocation().isBlank()
                || destination.getEstimatedDuration() == null || destination.getEstimatedDuration() < 10
                || destination.getDescription() == null || destination.getDescription().isBlank()
                || destination.getCulturalStory() == null || destination.getCulturalStory().isBlank()) {
            model.addAttribute("error", "All required fields must be filled (duration must be at least 10 minutes).");
            model.addAttribute("destination", destination);
            return "admin/destination-form";
        }
        destinationService.saveDestination(destination);
        return "redirect:/admin/dashboard?saved";
    }

    @PostMapping("/destinations/delete/{id}")
    public String deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return "redirect:/admin/dashboard?deleted";
    }
}