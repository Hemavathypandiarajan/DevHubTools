package DevHubTools.controller;

import DevHubTools.dto.ActionCountResponse;
import DevHubTools.dto.DevEventRequest;
import DevHubTools.dto.DeveloperStatsResponse;
import DevHubTools.dto.ProjectStatsResponse;
import DevHubTools.entity.DevEvent;
import DevHubTools.service.DevEventService; //=====
import DevHubTools.repository.DevEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/dev-events")
public class DevEventController {

    @Autowired
    private DevEventService service;

    @Autowired
    private DevEventRepository repository;

    @GetMapping("/test-endpoint")
    public String testEndpoint() {
        return "DevEventController is loaded!";
    }

    @PostMapping
    public ResponseEntity<DevEvent> createEvent(@RequestBody DevEventRequest request) {
        DevEvent saved = service.logEvent(request);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<DevEvent>> getAllEvents() {
        return ResponseEntity.ok(service.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DevEvent> getEvent(@PathVariable Long id) {
        DevEvent event = service.getEventById(id);
        if (event != null) {
            return ResponseEntity.ok(event);
        }
        return ResponseEntity.notFound().build();
    }

    // NEW: Get events by developer name (path variable)
    @GetMapping("/developer/{developer}")
    public ResponseEntity<List<DevEvent>> getEventsByDeveloperPath(@PathVariable String developer) {
        List<DevEvent> events = repository.findByDeveloper(developer);
        return ResponseEntity.ok(events);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DevEvent> updateEvent(@PathVariable Long id, @RequestBody DevEventRequest request) {
        DevEvent updated = service.updateEvent(id, request);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        service.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter/last-days")
    public ResponseEntity<List<DevEvent>> getEventsLastNDays(@RequestParam int days) {
        return ResponseEntity.ok(service.getEventsLastNDays(days));
    }

    @GetMapping("/filter/date-range")
    public ResponseEntity<List<DevEvent>> getEventsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(service.getEventsByDateRange(start, end));
    }

    @GetMapping("/filter/developer")
    public ResponseEntity<List<DevEvent>> getEventsByDeveloper(@RequestParam String name) {
        return ResponseEntity.ok(service.getEventsByDeveloper(name));
    }

    @GetMapping("/filter/project")
    public ResponseEntity<List<DevEvent>> getEventsByProject(@RequestParam String name) {
        return ResponseEntity.ok(service.getEventsByProject(name));
    }

    @GetMapping("/filter/action")
    public ResponseEntity<List<DevEvent>> getEventsByAction(@RequestParam String name) {
        return ResponseEntity.ok(service.getEventsByAction(name));
    }

    @GetMapping("/stats/actions")
    public ResponseEntity<List<ActionCountResponse>> getActionStats() {
        List<Object[]> rawData = service.getActionCounts();
        List<ActionCountResponse> stats = new ArrayList<>();
        for (Object[] row : rawData) {
            stats.add(new ActionCountResponse((String) row[0], (Long) row[1]));
        }
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/stats/action")
    public ResponseEntity<ActionCountResponse> getActionCount(@RequestParam("name") String action) {
        Long count = service.getCountForAction(action);
        return ResponseEntity.ok(new ActionCountResponse(action, count));
    }

    @GetMapping("/stats/developers")
    public ResponseEntity<List<DeveloperStatsResponse>> getDeveloperStats() {
        List<Object[]> rawData = service.getDeveloperStats();
        List<DeveloperStatsResponse> stats = new ArrayList<>();
        for (Object[] row : rawData) {
            stats.add(new DeveloperStatsResponse((String) row[0], (Long) row[1]));
        }
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/stats/projects")
    public ResponseEntity<List<ProjectStatsResponse>> getProjectStats() {
        List<Object[]> rawData = service.getProjectStats();
        List<ProjectStatsResponse> stats = new ArrayList<>();
        for (Object[] row : rawData) {
            stats.add(new ProjectStatsResponse((String) row[0], (Long) row[1]));
        }
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/stats/build-success-rate")
    public ResponseEntity<List<ActionCountResponse>> getBuildSuccessRate() {
        List<Object[]> rawData = service.getBuildSuccessRate();
        List<ActionCountResponse> stats = new ArrayList<>();
        for (Object[] row : rawData) {
            stats.add(new ActionCountResponse((String) row[0], (Long) row[1]));
        }
        return ResponseEntity.ok(stats);
    }

    @PostMapping("/seed-old-data")
    public ResponseEntity<String> seedOldData() {
        DevEvent jan = new DevEvent();
        jan.setDeveloper("alice-jan");
        jan.setAction("BUILD_SUCCESS");
        jan.setProjectName("lexilearn-api");
        jan.setTimestamp(LocalDateTime.of(2025, 1, 15, 9, 0, 0));
        jan.setMetadata("january-old-event");
        repository.save(jan);

        DevEvent nov1 = new DevEvent();
        nov1.setDeveloper("bob-nov");
        nov1.setAction("BUILD_FAILED");
        nov1.setProjectName("admin-portal");
        nov1.setTimestamp(LocalDateTime.of(2025, 11, 10, 14, 30, 0));
        nov1.setMetadata("november-old-event");
        repository.save(nov1);

        DevEvent nov2 = new DevEvent();
        nov2.setDeveloper("charlie-nov");
        nov2.setAction("BUILD_SUCCESS");
        nov2.setProjectName("payments-service");
        nov2.setTimestamp(LocalDateTime.of(2025, 11, 5, 10, 15, 0));
        nov2.setMetadata("november-old-event-2");
        repository.save(nov2);

        DevEvent dec1 = new DevEvent();
        dec1.setDeveloper("hemavathy-dec");
        dec1.setAction("BUILD_SUCCESS");
        dec1.setProjectName("lexilearn-api");
        dec1.setTimestamp(LocalDateTime.of(2025, 12, 14, 22, 3, 41));
        dec1.setMetadata("december-recent");
        repository.save(dec1);

        DevEvent dec2 = new DevEvent();
        dec2.setDeveloper("hemavathy-dec");
        dec2.setAction("BUILD_FAILED");
        dec2.setProjectName("admin-portal");
        dec2.setTimestamp(LocalDateTime.of(2025, 12, 14, 22, 3, 55));
        dec2.setMetadata("december-recent");
        repository.save(dec2);

        DevEvent dec3 = new DevEvent();
        dec3.setDeveloper("rohit-dec");
        dec3.setAction("BUILD_SUCCESS");
        dec3.setProjectName("payments-service");
        dec3.setTimestamp(LocalDateTime.of(2025, 12, 12, 22, 4, 9));
        dec3.setMetadata("december-recent");
        repository.save(dec3);

        return ResponseEntity.ok("✅ 6 test events seeded successfully!");
    }
}
