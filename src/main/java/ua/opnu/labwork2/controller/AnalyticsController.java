package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/events/count")
    public ResponseEntity<String> countEvents() {
        return ResponseEntity.ok(
                "GET /analytics/events/count OK"
        );
    }

    @GetMapping("/organizers/count")
    public ResponseEntity<String> countOrganizers() {
        return ResponseEntity.ok(
                "GET /analytics/organizers/count OK"
        );
    }

    @GetMapping("/events/active")
    public ResponseEntity<String> activeEvents() {
        return ResponseEntity.ok(
                "GET /analytics/events/active OK"
        );
    }

    @GetMapping("/halls/by-capacity")
    public ResponseEntity<String> hallsByCapacity() {
        return ResponseEntity.ok(
                "GET /analytics/halls/by-capacity OK"
        );
    }

    @GetMapping("/buildings/workload")
    public ResponseEntity<String> buildingsWorkload() {
        return ResponseEntity.ok(
                "GET /analytics/buildings/workload OK"
        );
    }
}