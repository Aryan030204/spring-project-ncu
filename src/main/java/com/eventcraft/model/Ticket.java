package com.eventcraft.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Event ID is required")
    @Column(name = "event_id")
    private Long eventId;

    @NotNull(message = "Start date is required")
    @Column(name = "start_date")
    private LocalDateTime startDate;

    @NotNull(message = "End date is required")
    @Column(name = "end_date")
    private LocalDateTime endDate;

    @NotNull(message = "User ID is required")
    @Column(name = "user_id")
    private Long userId;

    public Ticket() {
    }

    public Ticket(Long eventId, LocalDateTime startDate, LocalDateTime endDate, Long userId) {
        this.eventId = eventId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.userId = userId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
