package com.event.eventmanagementsystem.repository;

import com.event.eventmanagementsystem.model.Attendee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendeeRepository extends JpaRepository<Attendee, Long> {

    long countByEventId(Long eventId);

    // NEW: Finds the most recently created attendee by email
    Attendee findFirstByEmailOrderByIdDesc(String email);
}
