package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/events")
    public ResponseEntity<String> searchEvents(
            @RequestParam String query
    ) {
        return ResponseEntity.ok(
                "GET /search/events OK: " + query
        );
    }

    @GetMapping("/organizers")
    public ResponseEntity<String> searchOrganizers(
            @RequestParam String query
    ) {
        return ResponseEntity.ok(
                "GET /search/organizers OK: " + query
        );
    }

    @GetMapping("/halls")
    public ResponseEntity<String> searchHalls(
            @RequestParam String query
    ) {
        return ResponseEntity.ok(
                "GET /search/halls OK: " + query
        );
    }
}