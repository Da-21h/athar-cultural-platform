package com.athar.controller;

import com.athar.entity.Journey;
import com.athar.entity.User;
import com.athar.service.JourneyService;
import com.athar.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class JourneyController {

    private final JourneyService journeyService;
    private final UserService userService;

    public JourneyController(JourneyService journeyService, UserService userService) {
        this.journeyService = journeyService;
        this.userService = userService;
    }

    @GetMapping("/journey/plan")
    public String showPlanForm() {
        return "user/journey-plan";
    }

    @PostMapping("/journey/plan")
    public String createJourney(@RequestParam(required = false) List<String> interests,
                                @RequestParam int availableTime,
                                Principal principal,
                                Model model) {
        try {
            User user = userService.findByEmail(principal.getName());
            Journey journey = journeyService.createPersonalizedJourney(user, interests, availableTime);
            return "redirect:/my-journeys/" + journey.getJourneyId();
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "user/journey-plan";
        }
    }
}