package com.athar.repository;

import com.athar.entity.Journey;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JourneyRepository extends JpaRepository<Journey, Long> {
    List<Journey> findByUserUserIdOrderByJourneyDateDesc(Long userId);
}