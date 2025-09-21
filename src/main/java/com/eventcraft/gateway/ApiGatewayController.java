package com.eventcraft.gateway;

import com.eventcraft.controller.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/gateway")
public class ApiGatewayController {

    @Autowired
    private AuthController authController;

    @Autowired
    private UserController userController;

    @Autowired
    private OrganizerController organizerController;

    @Autowired
    private AttendeeController attendeeController;

    @Autowired
    private AdminController adminController;

    // Authentication Routes
    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        return authController.login(loginRequest);
    }

    @PostMapping("/auth/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody com.eventcraft.model.User user) {
        return authController.signup(user);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<Map<String, String>> logout() {
        return authController.logout();
    }

    // User Routes
    @GetMapping("/user/profile")
    public ResponseEntity<Map<String, Object>> getProfile(@RequestParam Long userId) {
        return userController.getProfile(userId);
    }

    @PutMapping("/user/profile")
    public ResponseEntity<Map<String, Object>> updateProfile(@RequestParam Long userId,
            @RequestBody com.eventcraft.model.User userDetails) {
        return userController.updateProfile(userId, userDetails);
    }

    @DeleteMapping("/user/profile")
    public ResponseEntity<Map<String, String>> deleteProfile(@RequestParam Long userId) {
        return userController.deleteProfile(userId);
    }

    // Organizer Routes
    @PostMapping("/organizer/event/create")
    public ResponseEntity<Map<String, Object>> createEvent(@RequestBody com.eventcraft.model.Event eventRequest) {
        return organizerController.createEvent(eventRequest);
    }

    @PutMapping("/organizer/event/{eventId}")
    public ResponseEntity<Map<String, Object>> updateEvent(@PathVariable Long eventId,
            @RequestBody com.eventcraft.model.Event eventDetails) {
        return organizerController.updateEvent(eventId, eventDetails);
    }

    @DeleteMapping("/organizer/event/{eventId}")
    public ResponseEntity<Map<String, String>> deleteEvent(@PathVariable Long eventId) {
        return organizerController.deleteEvent(eventId);
    }

    @GetMapping("/organizer/me/events/scheduled")
    public ResponseEntity<Map<String, Object>> getMyEvents(@RequestParam Long organizerId) {
        return organizerController.getMyEvents(organizerId);
    }

    @PatchMapping("/organizer/me/events/{eventId}/toggle")
    public ResponseEntity<Map<String, Object>> toggleRegistrations(@PathVariable Long eventId) {
        return organizerController.toggleRegistrations(eventId);
    }

    // Attendee Routes
    @GetMapping("/attendee/events/all")
    public ResponseEntity<Map<String, Object>> getAllEvents() {
        return attendeeController.getAllEvents();
    }

    @PostMapping("/attendee/event/{eventId}/book")
    public ResponseEntity<Map<String, Object>> bookTicket(@PathVariable Long eventId,
            @RequestParam Long userId) {
        return attendeeController.bookTicket(eventId, userId);
    }

    @DeleteMapping("/attendee/ticket/{eventId}/cancel")
    public ResponseEntity<Map<String, String>> cancelTicket(@PathVariable Long eventId,
            @RequestParam Long userId) {
        return attendeeController.cancelTicket(eventId, userId);
    }

    @PostMapping("/attendee/event/{eventId}/feedback")
    public ResponseEntity<Map<String, Object>> giveFeedback(@PathVariable Long eventId,
            @RequestParam Long userId,
            @RequestBody Map<String, String> feedbackRequest) {
        return attendeeController.giveFeedback(eventId, userId, feedbackRequest);
    }

    @GetMapping("/attendee/me/events/booked")
    public ResponseEntity<Map<String, Object>> getMyTickets(@RequestParam Long userId) {
        return attendeeController.getMyTickets(userId);
    }

    // Admin Routes
    @GetMapping("/admin/users/all")
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        return adminController.getAllUsers();
    }

    @PatchMapping("/admin/users/{userId}/report")
    public ResponseEntity<Map<String, Object>> reportUser(@PathVariable Long userId) {
        return adminController.reportUser(userId);
    }

    @PatchMapping("/admin/users/{userId}/promote")
    public ResponseEntity<Map<String, Object>> promoteUser(@PathVariable Long userId) {
        return adminController.promoteUser(userId);
    }

    @GetMapping("/admin/me/analytics")
    public ResponseEntity<Map<String, Object>> getAnalytics() {
        return adminController.getAnalytics();
    }
}