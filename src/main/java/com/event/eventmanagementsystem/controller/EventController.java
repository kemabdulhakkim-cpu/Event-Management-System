package com.event.eventmanagementsystem.controller;

import com.event.eventmanagementsystem.model.Event;
import com.event.eventmanagementsystem.model.Attendee;
import com.event.eventmanagementsystem.model.Feedback;
import com.event.eventmanagementsystem.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    // POST: /api/events (For organizers to create an event)
    @PostMapping
    public Event addEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    // GET: /api/events (To view all events)
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // POST: /api/events/{eventId}/register (To register an attendee)
    @PostMapping("/{eventId}/register")
    public ResponseEntity<String> register(@PathVariable Long eventId,
                                           @RequestBody Attendee attendee) {

        // FIX: The service now returns an Attendee object or null.
        // We check if the returned object is not null for success.
        Attendee savedAttendee = eventService.registerAttendee(eventId, attendee);

        if (savedAttendee != null) {
            return ResponseEntity.ok("Attendee registered successfully with ID: " + savedAttendee.getId());
        } else {
            return ResponseEntity.badRequest().body("Registration failed: Event is full or not found.");
        }
    }

    // POST: /api/events/feedback (To submit feedback)
    @PostMapping("/feedback")
    public Feedback submitFeedback(@RequestBody Feedback feedback) {
        return eventService.submitFeedback(feedback);
    }

    // GET: /api/events/{eventId}/rating (Smart Feature: View average rating)
    @GetMapping("/{eventId}/rating")
    public ResponseEntity<String> getAverageRating(@PathVariable Long eventId) {
        double rating = eventService.getAverageRating(eventId);
        if (rating == 0.0) {
            return ResponseEntity.ok("Event ID " + eventId + ": No feedback submitted yet.");
        }
        return ResponseEntity.ok(String.format("Average Rating for Event ID %d: %.2f", eventId, rating));
    }
}
