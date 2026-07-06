package com.event.eventmanagementsystem.service;

import com.event.eventmanagementsystem.model.Event;
import com.event.eventmanagementsystem.model.Attendee;
import com.event.eventmanagementsystem.model.Feedback;
import com.event.eventmanagementsystem.repository.AttendeeRepository;
import com.event.eventmanagementsystem.repository.EventRepository;
import com.event.eventmanagementsystem.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import org.springframework.format.annotation.DateTimeFormat;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private AttendeeRepository attendeeRepository;
    @Autowired
    private FeedbackRepository feedbackRepository;

    // --- Event CRUD ---
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long eventId) {
        return eventRepository.findById(eventId).orElse(null);
    }

    public void deleteEvent(Long eventId) {
        eventRepository.deleteById(eventId);
    }

    // --- NEW: FINDER METHODS FOR REPORTS ---
    public List<Attendee> findAllAttendees() {
        return attendeeRepository.findAll();
    }

    public List<Feedback> findAllFeedback() {
        return feedbackRepository.findAll();
    }

    // --- Registration Logic ---
    public Attendee registerAttendee(Long eventId, Attendee attendee) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);

        if (eventOpt.isPresent()) {
            Event event = eventOpt.get();
            if (event.getRegisteredCount() < event.getCapacity()) {

                attendee.setEventId(eventId);
                Attendee savedAttendee = attendeeRepository.save(attendee);

                event.setRegisteredCount(event.getRegisteredCount() + 1);
                eventRepository.save(event);

                return savedAttendee;
            }
        }
        return null;
    }

    // --- Feedback Logic ---
    public Feedback submitFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    // --- Smart Reporting Feature ---
    public double getAverageRating(Long eventId) {
        List<Feedback> feedbackList = feedbackRepository.findByEventId(eventId);

        if (feedbackList.isEmpty()) {
            return 0.0;
        }

        return feedbackList.stream()
                .mapToInt(Feedback::getRating)
                .average()
                .orElse(0.0);
    }

    // --- Utility ---
    public Attendee findAttendeeByEmail(String email) {
        return attendeeRepository.findFirstByEmailOrderByIdDesc(email);
    }
}
