package com.athar.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "journeys")
public class Journey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "journey_id")
    private Long journeyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "selected_interests", nullable = false, length = 255)
    private String selectedInterests;

    @Column(name = "available_time", nullable = false)
    private Integer availableTime;

    @Column(name = "journey_date", nullable = false)
    private LocalDate journeyDate;

    public Long getJourneyId() { return journeyId; }
    public void setJourneyId(Long journeyId) { this.journeyId = journeyId; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSelectedInterests() { return selectedInterests; }
    public void setSelectedInterests(String selectedInterests) { this.selectedInterests = selectedInterests; }
    public Integer getAvailableTime() { return availableTime; }
    public void setAvailableTime(Integer availableTime) { this.availableTime = availableTime; }
    public LocalDate getJourneyDate() { return journeyDate; }
    public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }
}