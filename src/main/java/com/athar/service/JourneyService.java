package com.athar.service;

import com.athar.entity.Destination;
import com.athar.entity.Journey;
import com.athar.entity.JourneyDestination;
import com.athar.entity.User;
import com.athar.repository.DestinationRepository;
import com.athar.repository.JourneyDestinationRepository;
import com.athar.repository.JourneyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class JourneyService {

    private final JourneyRepository journeyRepository;
    private final DestinationRepository destinationRepository;
    private final JourneyDestinationRepository journeyDestinationRepository;

    public JourneyService(JourneyRepository journeyRepository,
                          DestinationRepository destinationRepository,
                          JourneyDestinationRepository journeyDestinationRepository) {
        this.journeyRepository = journeyRepository;
        this.destinationRepository = destinationRepository;
        this.journeyDestinationRepository = journeyDestinationRepository;
    }

    @Transactional
    public Journey createPersonalizedJourney(User user, List<String> interests, int availableTime) {
        if (availableTime < 30) {
            throw new IllegalArgumentException("Available time must be at least 30 minutes.");
        }

        List<Destination> candidates = (interests == null || interests.isEmpty())
                ? destinationRepository.findAll()
                : destinationRepository.findByCategoryIn(interests);

        if (candidates.isEmpty()) {
            candidates = destinationRepository.findAll();
        }

        // ترتيب بسيط حسب المدة لتضمين أكبر عدد مناسب للوقت المتاح
        candidates.sort(Comparator.comparingInt(Destination::getEstimatedDuration));

        List<Destination> selected = new ArrayList<>();
        int totalTime = 0;
        for (Destination d : candidates) {
            if (totalTime + d.getEstimatedDuration() <= availableTime) {
                selected.add(d);
                totalTime += d.getEstimatedDuration();
            }
        }

        if (selected.isEmpty() && !candidates.isEmpty()) {
            selected.add(candidates.get(0));
        }

        Journey journey = new Journey();
        journey.setUser(user);
        journey.setTitle("Al-Balad Cultural Journey (" + availableTime + " mins)");
        journey.setSelectedInterests((interests == null || interests.isEmpty()) ? "ALL" : String.join(",", interests));
        journey.setAvailableTime(availableTime);
        journey.setJourneyDate(LocalDate.now());
        Journey savedJourney = journeyRepository.save(journey);

        int order = 1;
        for (Destination dest : selected) {
            JourneyDestination jd = new JourneyDestination();
            jd.setJourney(savedJourney);
            jd.setDestination(dest);
            jd.setVisitOrder(order++);
            jd.setIsVisited(false);
            journeyDestinationRepository.save(jd);
        }

        return savedJourney;
    }

    public List<Journey> getUserJourneys(Long userId) {
        return journeyRepository.findByUserUserIdOrderByJourneyDateDesc(userId);
    }

    public Journey getJourneyById(Long journeyId) {
        return journeyRepository.findById(journeyId)
                .orElseThrow(() -> new IllegalArgumentException("Journey not found."));
    }
}