package com.event.eventmanagementsystem.controller;

import com.event.eventmanagementsystem.model.Event;
import com.event.eventmanagementsystem.model.Attendee;
import com.event.eventmanagementsystem.model.Feedback;
import com.event.eventmanagementsystem.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WebController {

    @Autowired
    private EventService eventService;

    // 1. Root/Home Page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", "Smart Event Registration System");
        return "index";
    }

    // 2. Event List Page: Maps to /events/list
    @GetMapping("/events/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.getAllEvents());
        return "event-list";
    }

    // --- NEW: Reports Page Controller (View all Attendee/Feedback Data) ---
    @GetMapping("/reports")
    public String showReports(Model model) {
        // Fetch data for the two new tables
        model.addAttribute("allAttendees", eventService.findAllAttendees());
        model.addAttribute("allFeedback", eventService.findAllFeedback());

        return "reports"; // Loads reports.html
    }

    // --- ADMIN: ADD EVENT FORM (GET) ---
    @GetMapping("/events/add")
    public String showAddEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "event-add-form"; // event-add-form.html
    }

    // --- ADMIN: HANDLE EVENT CREATION (POST) ---
    @PostMapping("/events/add")
    public String handleAddEvent(@ModelAttribute Event event, RedirectAttributes redirectAttributes) {
        eventService.createEvent(event);
        redirectAttributes.addFlashAttribute("successMessage", "Event '" + event.getName() + "' created successfully!");
        return "redirect:/events/list";
    }

    // --- ADMIN: HANDLE EVENT DELETION (POST) ---
    @PostMapping("/events/delete/{eventId}")
    public String handleDeleteEvent(@PathVariable Long eventId, RedirectAttributes redirectAttributes) {
        try {
            eventService.deleteEvent(eventId);
            redirectAttributes.addFlashAttribute("successMessage", "Event ID " + eventId + " deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting event: " + e.getMessage());
        }
        return "redirect:/events/list";
    }

    // --- REGISTRATION ---

    // 3. GET: Show Registration Form (/events/register)
    @GetMapping("/events/register")
    public String showRegistrationForm(@RequestParam(required = false) Long eventId, Model model) {
        Event event = eventId != null ? eventService.getEventById(eventId) : null;
        model.addAttribute("event", event);
        model.addAttribute("attendee", new Attendee());
        return "register-form";
    }

    // 4. POST: Handle Registration Submission
    @PostMapping("/events/register")
    public String handleRegistration(@ModelAttribute Attendee attendee, Model model) {
        if (attendee.getEventId() == null) {
            model.addAttribute("errorMessage", "Registration failed: Event ID missing.");
            return "register-form";
        }

        Attendee savedAttendee = eventService.registerAttendee(attendee.getEventId(), attendee);

        if (savedAttendee != null) {
            // Success
            model.addAttribute("message", "Registration successful!");
            model.addAttribute("event", eventService.getEventById(savedAttendee.getEventId()));
            model.addAttribute("attendee", savedAttendee);

            return "registration-success";
        } else {
            // Failure
            model.addAttribute("errorMessage", "Registration failed. Event may be full or capacity exceeded.");
            Event event = eventService.getEventById(attendee.getEventId());
            model.addAttribute("event", event);
            return "register-form";
        }
    }

    // --- FEEDBACK ---

    // 5. GET: Show Feedback Form (/feedback/submit)
    @GetMapping("/feedback/submit")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        model.addAttribute("events", eventService.getAllEvents());
        return "feedback-form";
    }

    // 6. POST: Handle Feedback Submission
    @PostMapping("/feedback/submit")
    public String handleFeedback(@ModelAttribute Feedback feedback, RedirectAttributes redirectAttributes) {
        if (feedback.getEventId() == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Event selection is required.");
            return "redirect:/feedback/submit";
        }

        eventService.submitFeedback(feedback);
        redirectAttributes.addFlashAttribute("successMessage", "Thank you! Feedback submitted successfully.");
        return "redirect:/feedback/submit";
    }
}
