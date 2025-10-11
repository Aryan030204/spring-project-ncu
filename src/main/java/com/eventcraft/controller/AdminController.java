package com.eventcraft.controller;

import com.eventcraft.model.User;
import com.eventcraft.service.UserService;
import com.eventcraft.service.EventService;
import com.eventcraft.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private EventService eventService;

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/users/all")
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("users", users);
        response.put("count", users.size());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/users/{userId}/report")
    public ResponseEntity<Map<String, Object>> reportUser(@PathVariable Long userId) {
        User user = userService.reportUser(userId);
        if (user != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "User reported successfully");
            response.put("user", user);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "User not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PatchMapping("/users/{userId}/promote")
    public ResponseEntity<Map<String, Object>> promoteUser(@PathVariable Long userId) {
        User user = userService.promoteUser(userId);
        if (user != null) {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "User promoted successfully");
            response.put("user", user);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("message", "User not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping("/me/analytics")
    public ResponseEntity<Map<String, Object>> getAnalytics() {
        Map<String, Object> analytics = new HashMap<>();

        // Get total counts
        List<User> allUsers = userService.getAllUsers();
        List<com.eventcraft.model.Event> allEvents = eventService.getAllEvents();
        List<com.eventcraft.model.Feedback> allFeedbacks = feedbackService.getAllFeedbacks();

        analytics.put("totalUsers", allUsers.size());
        analytics.put("totalEvents", allEvents.size());
        analytics.put("totalFeedbacks", allFeedbacks.size());

        // Count users by role
        long adminCount = allUsers.stream().filter(u -> u.getRole().name().equals("ADMIN")).count();
        long organizerCount = allUsers.stream().filter(u -> u.getRole().name().equals("ORGANIZER")).count();
        long attendeeCount = allUsers.stream().filter(u -> u.getRole().name().equals("ATTENDEE")).count();

        Map<String, Long> userRoleStats = new HashMap<>();
        userRoleStats.put("admins", adminCount);
        userRoleStats.put("organizers", organizerCount);
        userRoleStats.put("attendees", attendeeCount);
        analytics.put("userRoleStats", userRoleStats);

        // Count events by registration status
        long openEvents = allEvents.stream().filter(e -> e.getRegistrationOpen()).count();
        long closedEvents = allEvents.stream().filter(e -> !e.getRegistrationOpen()).count();

        Map<String, Long> eventStats = new HashMap<>();
        eventStats.put("openEvents", openEvents);
        eventStats.put("closedEvents", closedEvents);
        analytics.put("eventStats", eventStats);

        return ResponseEntity.ok(analytics);
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
