package com.athar.controller;

import com.athar.entity.Destination;
import com.athar.entity.Journey;
import com.athar.entity.User;
import com.athar.service.JourneyDestinationService;
import com.athar.service.JourneyService;
import com.athar.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class JourneyDestinationController {

    private final JourneyService journeyService;
    private final JourneyDestinationService journeyDestinationService;
    private final UserService userService;

    public JourneyDestinationController(JourneyService journeyService,
                                        JourneyDestinationService journeyDestinationService,
                                        UserService userService) {
        this.journeyService = journeyService;
        this.journeyDestinationService = journeyDestinationService;
        this.userService = userService;
    }

    @GetMapping("/my-journeys")
    public String myJourneys(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        List<Journey> journeys = journeyService.getUserJourneys(user.getUserId());

        Map<Long, Integer> progressMap = new LinkedHashMap<>();
        for (Journey j : journeys) {
            progressMap.put(j.getJourneyId(), journeyDestinationService.calculateProgressPercentage(j.getJourneyId()));
        }

        model.addAttribute("journeys", journeys);
        model.addAttribute("progressMap", progressMap);
        return "user/my-journeys";
    }

    @GetMapping("/my-journeys/{journeyId}")
    public String journeyDetails(@PathVariable Long journeyId, Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        Journey journey = journeyService.getJourneyById(journeyId);

        if (!journey.getUser().getUserId().equals(user.getUserId())) {
            throw new SecurityException("Access denied to this journey.");
        }

        model.addAttribute("journey", journey);
        model.addAttribute("stops", journeyDestinationService.getStopsForJourney(journeyId));
        model.addAttribute("progress", journeyDestinationService.calculateProgressPercentage(journeyId));
        return "user/journey-details";
    }

    @PostMapping("/my-journeys/{journeyId}/visit/{destinationId}")
    public String markVisited(@PathVariable Long journeyId,
                              @PathVariable Long destinationId,
                              Principal principal) {
        User user = userService.findByEmail(principal.getName());
        journeyDestinationService.markAsVisited(journeyId, destinationId, user);
        return "redirect:/my-journeys/" + journeyId;
    }

    @GetMapping("/passport")
    public String culturalPassport(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        List<Destination> stamps = journeyDestinationService.getCulturalPassportStamps(user.getUserId());
        model.addAttribute("user", user);
        model.addAttribute("stamps", stamps);
        model.addAttribute("totalStamps", stamps.size());
        return "user/passport";
    }
}