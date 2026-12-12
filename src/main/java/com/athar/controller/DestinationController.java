package com.athar.controller;

import com.athar.service.DestinationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DestinationController {

    private final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping("/destinations")
    public String exploreDestinations(@RequestParam(required = false, defaultValue = "ALL") String category,
                                      Model model) {
        model.addAttribute("destinations", destinationService.getDestinationsByCategory(category));
        model.addAttribute("selectedCategory", category);
        return "user/explore";
    }

    @GetMapping("/destinations/{id}")
    public String destinationDetails(@PathVariable Long id, Model model) {
        model.addAttribute("destination", destinationService.getDestinationById(id));
        return "user/destination-details";
    }
}