package com.nicholas.inventory.controller;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Health check REST controller.
 *
 * Junior Developer Note:
 * Exposing a lightweight {@code /api/v1/health} endpoint allows Docker
 * healthchecks, load balancers, and integration tests to verify that the
 * Spring MVC dispatcher servlet is up and responding.
 */
@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> checkHealth() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", "UP");
        body.put("service", "inventory-order-service");
        body.put("timestamp", Instant.now().toString());
        return ResponseEntity.ok(body);
    }
}
