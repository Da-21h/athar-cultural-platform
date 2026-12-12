package com.athar.controller;

import com.athar.entity.Destination;
import com.athar.entity.Journey;
import com.athar.entity.JourneyDestination;
import com.athar.entity.User;
import com.athar.service.DestinationService;
import com.athar.service.JourneyDestinationService;
import com.athar.service.JourneyService;
import com.athar.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AtharRestController {

    private final DestinationService destinationService;
    private final JourneyService journeyService;
    private final JourneyDestinationService journeyDestinationService;
    private final UserService userService;

    public AtharRestController(DestinationService destinationService,
                               JourneyService journeyService,
                               JourneyDestinationService journeyDestinationService,
                               UserService userService) {
        this.destinationService = destinationService;
        this.journeyService = journeyService;
        this.journeyDestinationService = journeyDestinationService;
        this.userService = userService;
    }

    @GetMapping("/destinations")
    public List<Destination> getDestinations(@RequestParam(required = false, defaultValue = "ALL") String category) {
        return destinationService.getDestinationsByCategory(category);
    }

    @GetMapping("/destinations/{id}")
    public Destination getDestinationById(@PathVariable Long id) {
        return destinationService.getDestinationById(id);
    }

    @PostMapping("/journeys/recommend")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> recommendJourney(@Valid @RequestBody RecommendRequest request,
                                                Principal principal) {
        User user = userService.findByEmail(principal.getName());
        Journey journey = journeyService.createPersonalizedJourney(user, request.interests(), request.availableTime());
        List<JourneyDestination> stops = journeyDestinationService.getStopsForJourney(journey.getJourneyId());

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("journeyId", journey.getJourneyId());
        body.put("title", journey.getTitle());
        body.put("availableTime", journey.getAvailableTime());
        body.put("stopsCount", stops.size());
        body.put("stops", stops.stream().map(s -> Map.of(
                "order", s.getVisitOrder(),
                "destinationId", s.getDestination().getDestinationId(),
                "name", s.getDestination().getName(),
                "duration", s.getDestination().getEstimatedDuration(),
                "visited", s.getIsVisited()
        )).toList());

        return body;
    }

    @PatchMapping("/journeys/{journeyId}/visit/{destId}")
    public Map<String, Object> markVisited(@PathVariable Long journeyId,
                                           @PathVariable Long destId,
                                           Principal principal) {
        User user = userService.findByEmail(principal.getName());
        journeyDestinationService.markAsVisited(journeyId, destId, user);
        int progress = journeyDestinationService.calculateProgressPercentage(journeyId);
        return Map.of("journeyId", journeyId, "destinationId", destId, "visited", true, "progressPercentage", progress);
    }

    @GetMapping("/passport")
    public Map<String, Object> getPassport(Principal principal) {
        User user = userService.findByEmail(principal.getName());
        List<Destination> stamps = journeyDestinationService.getCulturalPassportStamps(user.getUserId());
        return Map.of("user", user.getFullName(), "totalStamps", stamps.size(), "stamps", stamps);
    }

    @PostMapping("/admin/destinations")
    @ResponseStatus(HttpStatus.CREATED)
    public Destination createDestination(@Valid @RequestBody DestinationRequest req) {
        Destination d = new Destination();
        d.setName(req.name());
        d.setCategory(req.category());
        d.setLocation(req.location());
        d.setEstimatedDuration(req.estimatedDuration());
        d.setDescription(req.description());
        d.setCulturalStory(req.culturalStory());
        d.setImageUrl(req.imageUrl());
        return destinationService.saveDestination(d);
    }

    @PutMapping("/admin/destinations/{id}")
    public Destination updateDestination(@PathVariable Long id, @Valid @RequestBody DestinationRequest req) {
        Destination d = destinationService.getDestinationById(id);
        d.setName(req.name());
        d.setCategory(req.category());
        d.setLocation(req.location());
        d.setEstimatedDuration(req.estimatedDuration());
        d.setDescription(req.description());
        d.setCulturalStory(req.culturalStory());
        d.setImageUrl(req.imageUrl());
        return destinationService.saveDestination(d);
    }

    @DeleteMapping("/admin/destinations/{id}")
    public Map<String, String> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return Map.of("message", "Destination deleted successfully");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleBadRequest(IllegalArgumentException ex) {
        return Map.of("error", ex.getMessage() != null ? ex.getMessage() : "Bad request");
    }

    public record RecommendRequest(List<String> interests, @NotNull @Min(30) Integer availableTime) {}

    public record DestinationRequest(
            @NotBlank String name,
            @NotBlank String category,
            @NotBlank String location,
            @NotNull @Min(10) Integer estimatedDuration,
            @NotBlank String description,
            @NotBlank String culturalStory,
            String imageUrl) {}
}