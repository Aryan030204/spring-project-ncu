package com.eventcraft.configserver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/config")
@RefreshScope
public class ConfigServerController {

    @Value("${spring.application.name:config-server}")
    private String applicationName;

    @Value("${server.port:8888}")
    private String serverPort;

    @Value("${spring.profiles.active:default}")
    private String activeProfile;

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "Config Server");
        health.put("application", applicationName);
        health.put("port", serverPort);
        health.put("profile", activeProfile);
        health.put("timestamp", System.currentTimeMillis());
        return health;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", applicationName);
        info.put("port", serverPort);
        info.put("activeProfile", activeProfile);
        info.put("configServerUrl", "http://localhost:" + serverPort);
        info.put("endpoints", new String[] {
                "/config/health",
                "/config/info",
                "/{application}/{profile}",
                "/{application}/{profile}/{label}"
        });
        return info;
    }
}

