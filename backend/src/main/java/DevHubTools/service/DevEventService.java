package DevHubTools.service;

import DevHubTools.dto.DevEventRequest;
import DevHubTools.entity.DevEvent;
import DevHubTools.repository.DevEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DevEventService {

    @Autowired
    private DevEventRepository repository;

    // -------- CRUD OPERATIONS --------

    public DevEvent logEvent(DevEventRequest request) {
        DevEvent event = new DevEvent();
        event.setDeveloper(request.getDeveloper());
        event.setAction(request.getAction());
        event.setTimestamp(LocalDateTime.now()); // ALWAYS AUTO-GENERATE
        event.setMetadata(request.getMetadata());
        event.setProjectName(request.getProjectName());
        return repository.save(event);
    }

    public List<DevEvent> getAllEvents() {
        return repository.findAll();
    }

    public DevEvent getEventById(Long id) {
        Optional<DevEvent> event = repository.findById(id);
        return event.orElse(null);
    }

    public DevEvent updateEvent(Long id, DevEventRequest request) {
        Optional<DevEvent> optional = repository.findById(id);
        if (optional.isPresent()) {
            DevEvent event = optional.get();
            if (request.getDeveloper() != null) event.setDeveloper(request.getDeveloper());
            if (request.getAction() != null) event.setAction(request.getAction());
            if (request.getTimestamp() != null) event.setTimestamp(request.getTimestamp());
            if (request.getMetadata() != null) event.setMetadata(request.getMetadata());
            if (request.getProjectName() != null) event.setProjectName(request.getProjectName());
            return repository.save(event);
        }
        return null;
    }

    public void deleteEvent(Long id) {
        repository.deleteById(id);
    }

    // -------- BASIC STATS --------

    public List<Object[]> getActionCounts() {
        return repository.getActionCounts();
    }

    public Long getCountForAction(String action) {
        return repository.countByAction(action);
    }

    // -------- ADVANCED FILTERING --------

    public List<DevEvent> getEventsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return repository.findByDateRange(startDate, endDate);
    }

    public List<DevEvent> getEventsLastNDays(int days) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        return repository.findEventsSince(since);
    }

    public List<DevEvent> getEventsByDeveloper(String developer) {
        return repository.findByDeveloperOrderByTimestampDesc(developer);
    }

    public List<DevEvent> getEventsByProject(String projectName) {
        return repository.findByProjectNameOrderByTimestampDesc(projectName);
    }

    public List<DevEvent> getEventsByAction(String action) {
        return repository.findByActionOrderByTimestampDesc(action);
    }

    // -------- DASHBOARD STATISTICS --------

    public List<Object[]> getDeveloperStats() {
        return repository.getDeveloperStats();
    }

    public List<Object[]> getProjectStats() {
        return repository.getProjectStats();
    }

    public List<Object[]> getBuildSuccessRate() {
        return repository.getBuildSuccessRate();
    }
}
