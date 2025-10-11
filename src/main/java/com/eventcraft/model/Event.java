package com.eventcraft.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Event name is required")
    private String name;

    @NotBlank(message = "Event description is required")
    private String description;

    @NotNull(message = "Start date is required")
    @Column(name = "start_date")
    private LocalDateTime startDate;

    @NotNull(message = "End date is required")
    @Column(name = "end_date")
    private LocalDateTime endDate;

    @NotNull(message = "Scheduled by is required")
    @Column(name = "scheduled_by")
    private Long scheduledBy;

    @NotBlank(message = "Event type is required")
    private String type;

    @Column(name = "registration_open")
    private Boolean registrationOpen = true;

    @NotNull(message = "Price is required")
    private Double price;

    public Event() {
    }

    public Event(String name, String description, LocalDateTime startDate, LocalDateTime endDate,
            Long scheduledBy, String type, Double price) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.scheduledBy = scheduledBy;
        this.type = type;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public Long getScheduledBy() {
        return scheduledBy;
    }

    public void setScheduledBy(Long scheduledBy) {
        this.scheduledBy = scheduledBy;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getRegistrationOpen() {
        return registrationOpen;
    }

    public void setRegistrationOpen(Boolean registrationOpen) {
        this.registrationOpen = registrationOpen;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

<<<<<<< HEAD
<<<<<<< HEAD





=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
=======
>>>>>>> parent of b7e6217 (add apiGateway and configServer)
