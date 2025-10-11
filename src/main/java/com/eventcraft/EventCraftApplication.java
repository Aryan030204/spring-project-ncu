package com.eventcraft;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class EventCraftApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventCraftApplication.class, args);
    }
}
