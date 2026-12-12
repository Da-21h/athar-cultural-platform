package com.athar.service;

import com.athar.entity.Destination;
import com.athar.repository.DestinationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    public List<Destination> getAllDestinations() {
        return destinationRepository.findAll();
    }

    public List<Destination> getDestinationsByCategory(String category) {
        if (category == null || category.isBlank() || category.equalsIgnoreCase("ALL")) {
            return destinationRepository.findAll();
        }
        return destinationRepository.findByCategoryIgnoreCase(category);
    }

    public Destination getDestinationById(Long id) {
        return destinationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Destination not found with id: " + id));
    }

    public Destination saveDestination(Destination destination) {
        return destinationRepository.save(destination);
    }

    public void deleteDestination(Long id) {
        if (!destinationRepository.existsById(id)) {
            throw new IllegalArgumentException("Destination not found with id: " + id);
        }
        destinationRepository.deleteById(id);
    }
}