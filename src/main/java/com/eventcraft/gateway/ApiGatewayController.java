package com.eventcraft.gateway;

import com.eventcraft.gateway.filter.ApiGatewayFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Configuration
@RestController
public class ApiGatewayController {

    @Autowired
    private ApiGatewayFilter apiGatewayFilter;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route for User Service
                .route("user-service", r -> r.path("/api/users/**")
                        .filters(f -> f.filter(apiGatewayFilter.apply(new ApiGatewayFilter.Config()))
                                .stripPrefix(1))
                        .uri("http://localhost:8081"))

                // Route for Event Service
                .route("event-service", r -> r.path("/api/events/**")
                        .filters(f -> f.filter(apiGatewayFilter.apply(new ApiGatewayFilter.Config()))
                                .stripPrefix(1))
                        .uri("http://localhost:8082"))

                // Route for Ticket Service
                .route("ticket-service", r -> r.path("/api/tickets/**")
                        .filters(f -> f.filter(apiGatewayFilter.apply(new ApiGatewayFilter.Config()))
                                .stripPrefix(1))
                        .uri("http://localhost:8083"))

                // Route for Feedback Service
                .route("feedback-service", r -> r.path("/api/feedback/**")
                        .filters(f -> f.filter(apiGatewayFilter.apply(new ApiGatewayFilter.Config()))
                                .stripPrefix(1))
                        .uri("http://localhost:8084"))

                // Route for Auth Service
                .route("auth-service", r -> r.path("/api/auth/**")
                        .filters(f -> f.filter(apiGatewayFilter.apply(new ApiGatewayFilter.Config()))
                                .stripPrefix(1))
                        .uri("http://localhost:8085"))

                .build();
    }

    @GetMapping("/gateway/health")
    public Mono<Map<String, Object>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "API Gateway");
        health.put("timestamp", System.currentTimeMillis());
        return Mono.just(health);
    }

    @GetMapping("/gateway/routes")
    public Mono<Map<String, String>> routes() {
        Map<String, String> routes = new HashMap<>();
        routes.put("user-service", "/api/users/** -> http://localhost:8081");
        routes.put("event-service", "/api/events/** -> http://localhost:8082");
        routes.put("ticket-service", "/api/tickets/** -> http://localhost:8083");
        routes.put("feedback-service", "/api/feedback/** -> http://localhost:8084");
        routes.put("auth-service", "/api/auth/** -> http://localhost:8085");
        return Mono.just(routes);
    }
}
