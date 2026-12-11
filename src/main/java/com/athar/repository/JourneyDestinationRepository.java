package com.athar.repository;

import com.athar.entity.JourneyDestination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JourneyDestinationRepository extends JpaRepository<JourneyDestination, Long> {
    List<JourneyDestination> findByJourneyJourneyIdOrderByVisitOrderAsc(Long journeyId);
    Optional<JourneyDestination> findByJourneyJourneyIdAndDestinationDestinationId(Long journeyId, Long destinationId);
    List<JourneyDestination> findByJourneyUserUserIdAndIsVisitedTrue(Long userId);
}