package com.eventcraft;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "com.eventcraft.controller", "com.eventcraft.service",
        "com.eventcraft.repository", "com.eventcraft.model", "com.eventcraft.config", "com.eventcraft.configserver" })
public class EventCraftApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventCraftApplication.class, args);
    }
}
