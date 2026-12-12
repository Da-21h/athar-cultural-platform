package com.athar.service;

import com.athar.entity.Destination;
import com.athar.entity.JourneyDestination;
import com.athar.entity.User;
import com.athar.repository.JourneyDestinationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class JourneyDestinationService {

    private final JourneyDestinationRepository journeyDestinationRepository;

    public JourneyDestinationService(JourneyDestinationRepository journeyDestinationRepository) {
        this.journeyDestinationRepository = journeyDestinationRepository;
    }

    public List<JourneyDestination> getStopsForJourney(Long journeyId) {
        return journeyDestinationRepository.findByJourneyJourneyIdOrderByVisitOrderAsc(journeyId);
    }

    public JourneyDestination markAsVisited(Long journeyId, Long destinationId, User currentUser) {
        JourneyDestination jd = journeyDestinationRepository
                .findByJourneyJourneyIdAndDestinationDestinationId(journeyId, destinationId)
                .orElseThrow(() -> new IllegalArgumentException("Stop not found in this journey."));

        if (!jd.getJourney().getUser().getUserId().equals(currentUser.getUserId())) {
            throw new SecurityException("You are not allowed to update this journey.");
        }

        jd.setIsVisited(true);
        jd.setVisitedAt(LocalDateTime.now());
        return journeyDestinationRepository.save(jd);
    }

    public int calculateProgressPercentage(Long journeyId) {
        List<JourneyDestination> stops = getStopsForJourney(journeyId);
        if (stops.isEmpty()) {
            return 0;
        }
        long visited = stops.stream().filter(s -> Boolean.TRUE.equals(s.getIsVisited())).count();
        return (int) ((visited * 100) / stops.size());
    }

    public List<Destination> getCulturalPassportStamps(Long userId) {
        List<JourneyDestination> visitedStops =
                journeyDestinationRepository.findByJourneyUserUserIdAndIsVisitedTrue(userId);

        Map<Long, Destination> uniqueStamps = new LinkedHashMap<>();
        for (JourneyDestination jd : visitedStops) {
            Destination d = jd.getDestination();
            uniqueStamps.putIfAbsent(d.getDestinationId(), d);
        }
        return List.copyOf(uniqueStamps.values());
    }
}