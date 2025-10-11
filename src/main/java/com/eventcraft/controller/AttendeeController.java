package com.eventcraft.controller;

import com.eventcraft.model.Event;
import com.eventcraft.model.Feedback;
import com.eventcraft.model.Ticket;
import com.eventcraft.service.EventService;
import com.eventcraft.service.FeedbackService;
import com.eventcraft.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendee")
public class AttendeeController {

    @Autowired
    private EventService eventService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/events/all")
    public ResponseEntity<Map<String, Object>> getAllEvents() {
        List<Event> events = eventService.getAvailableEvents();
        Map<String, Object> response = new HashMap<>();
        response.put("events", events);
        response.put("count", events.size());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/event/{eventId}/book")
    public ResponseEntity<Map<String, Object>> bookTicket(@PathVariable Long eventId,
            @RequestParam Long userId) {
        Optional<Event> eventOpt = eventService.getEventById(eventId);
        if (eventOpt.isPresent()) {
            Event event = eventOpt.get();
            if (!event.getRegistrationOpen()) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Registration is closed for this event");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            if (ticketService.hasUserBookedEvent(userId, eventId)) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "You have already booked this event");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }

            Ticket ticket = new Ticket(eventId, event.getStartDate(), event.getEndDate(), userId);
            Ticket savedTicket = ticketService.createTicket(ticket);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Ticket booked successfully");
            response.put("ticket", savedTicket);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Event not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/ticket/{eventId}/cancel")
    public ResponseEntity<Map<String, String>> cancelTicket(@PathVariable Long eventId,
            @RequestParam Long userId) {
        if (ticketService.hasUserBookedEvent(userId, eventId)) {
            ticketService.cancelTicket(userId, eventId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Ticket cancelled successfully");
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> response = new HashMap<>();
            response.put("message", "No ticket found for this event");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping("/event/{eventId}/feedback")
    public ResponseEntity<Map<String, Object>> giveFeedback(@PathVariable Long eventId,
            @RequestParam Long userId,
            @Valid @RequestBody Map<String, String> feedbackRequest) {
        String comment = feedbackRequest.get("comment");
        Feedback feedback = new Feedback(userId, eventId, comment);
        Feedback savedFeedback = feedbackService.createFeedback(feedback);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Feedback submitted successfully");
        response.put("feedback", savedFeedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/me/events/booked")
    public ResponseEntity<Map<String, Object>> getMyTickets(@RequestParam Long userId) {
        List<Ticket> tickets = ticketService.getTicketsByUser(userId);
        Map<String, Object> response = new HashMap<>();
        response.put("tickets", tickets);
        response.put("count", tickets.size());
        return ResponseEntity.ok(response);
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
