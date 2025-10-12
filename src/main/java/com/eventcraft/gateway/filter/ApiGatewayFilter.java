package com.eventcraft.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Component
public class ApiGatewayFilter extends AbstractGatewayFilterFactory<ApiGatewayFilter.Config> {

    private static final Logger logger = LoggerFactory.getLogger(ApiGatewayFilter.class);

    public ApiGatewayFilter() {
        super(Config.class);
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return Arrays.asList("enabled");
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            ServerHttpResponse response = exchange.getResponse();

            // Log incoming request
            logger.info("Incoming request: {} {}", request.getMethod(), request.getURI());
            logger.info("Request headers: {}", request.getHeaders());

            // Add custom headers
            ServerHttpRequest modifiedRequest = request.mutate()
                    .header("X-Gateway-Request-Time", String.valueOf(System.currentTimeMillis()))
                    .header("X-Gateway-Service", "EventCraft-API-Gateway")
                    .build();

            // Add response headers
            response.getHeaders().add("X-Gateway-Response-Time", String.valueOf(System.currentTimeMillis()));
            response.getHeaders().add("X-Gateway-Service", "EventCraft-API-Gateway");

            // CORS headers
            response.getHeaders().add("Access-Control-Allow-Origin", "*");
            response.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            response.getHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization, X-Requested-With");

            // Handle preflight requests
            if (request.getMethod().name().equals("OPTIONS")) {
                response.setStatusCode(org.springframework.http.HttpStatus.OK);
                return response.setComplete();
            }

            // Continue with the chain
            return chain.filter(exchange.mutate().request(modifiedRequest).build())
                    .then(Mono.fromRunnable(() -> {
                        logger.info("Response status: {}", response.getStatusCode());
                        logger.info("Response headers: {}", response.getHeaders());
                    }));
        };
    }

    public static class Config {
        private boolean enabled = true;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }
    }
}

