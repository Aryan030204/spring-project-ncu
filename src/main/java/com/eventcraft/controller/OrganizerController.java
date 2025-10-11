package com.eventcraft.controller;

import com.eventcraft.model.Event;
import com.eventcraft.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/organizer")
public class OrganizerController {

    @Autowired
    private EventService eventService;

    @PostMapping("/event/create")
    public ResponseEntity<Map<String, Object>> createEvent(@Valid @RequestBody Event event) {
        Event savedEvent = eventService.createEvent(event);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Event created successfully");
        response.put("event", savedEvent);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/event/{eventId}")
    public ResponseEntity<Map<String, Object>> updateEvent(@PathVariable Long eventId,
            @Valid @RequestBody Event eventDetails) {
        Optional<Event> eventOpt = eventService.getEventById(eventId);
        if (eventOpt.isPresent()) {
            Event event = eventOpt.get();
            event.setName(eventDetails.getName());
            event.setDescription(eventDetails.getDescription());
            event.setStartDate(eventDetails.getStartDate());
            event.setEndDate(eventDetails.getEndDate());
            event.setType(eventDetails.getType());
            event.setPrice(eventDetails.getPrice());

            Event updatedEvent = eventService.updateEvent(event);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Event updated successfully");
            response.put("event", updatedEvent);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Event not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/event/{eventId}")
    public ResponseEntity<Map<String, String>> deleteEvent(@PathVariable Long eventId) {
        Optional<Event> eventOpt = eventService.getEventById(eventId);
        if (eventOpt.isPresent()) {
            eventService.deleteEvent(eventId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Event deleted successfully");
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Event not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping("/me/events/scheduled")
    public ResponseEntity<Map<String, Object>> getMyEvents(@RequestParam Long organizerId) {
        List<Event> events = eventService.getEventsByOrganizer(organizerId);
        Map<String, Object> response = new HashMap<>();
        response.put("events", events);
        response.put("count", events.size());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/me/events/{eventId}/toggle")
    public ResponseEntity<Map<String, Object>> toggleRegistrations(@PathVariable Long eventId) {
        Event event = eventService.toggleRegistration(eventId);
        if (event != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Registration status toggled successfully");
            response.put("event", event);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Event not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
