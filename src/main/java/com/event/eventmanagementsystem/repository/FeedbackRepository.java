package com.event.eventmanagementsystem.repository;

import com.event.eventmanagementsystem.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    // Custom method to fetch all feedback for a specific event
    List<Feedback> findByEventId(Long eventId);
}