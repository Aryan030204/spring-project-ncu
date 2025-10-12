package com.eventcraft.gateway.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GatewayService {

    private static final Logger logger = LoggerFactory.getLogger(GatewayService.class);

    // Simple in-memory cache for request tracking
    private final Map<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private final Map<String, Long> lastRequestTime = new ConcurrentHashMap<>();

    public Mono<Map<String, Object>> getGatewayStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRequests", requestCounts.values().stream().mapToInt(Integer::intValue).sum());
        stats.put("serviceStats", new HashMap<>(requestCounts));
        stats.put("lastRequestTimes", new HashMap<>(lastRequestTime));
        stats.put("timestamp", System.currentTimeMillis());

        logger.info("Gateway stats requested: {}", stats);
        return Mono.just(stats);
    }

    public void trackRequest(String serviceName) {
        requestCounts.merge(serviceName, 1, Integer::sum);
        lastRequestTime.put(serviceName, System.currentTimeMillis());
        logger.debug("Request tracked for service: {}", serviceName);
    }

    public Mono<Map<String, Object>> getServiceHealth(String serviceName) {
        Map<String, Object> health = new HashMap<>();
        health.put("service", serviceName);
        health.put("status", "UNKNOWN");
        health.put("lastRequest", lastRequestTime.getOrDefault(serviceName, 0L));
        health.put("requestCount", requestCounts.getOrDefault(serviceName, 0));

        // Simple health check - if we've seen requests recently, consider it healthy
        Long lastRequest = lastRequestTime.get(serviceName);
        if (lastRequest != null && (System.currentTimeMillis() - lastRequest) < 300000) { // 5 minutes
            health.put("status", "UP");
        } else {
            health.put("status", "DOWN");
        }

        return Mono.just(health);
    }
}

