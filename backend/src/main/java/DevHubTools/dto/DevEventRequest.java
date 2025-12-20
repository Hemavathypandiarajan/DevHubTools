package DevHubTools.dto;

import java.time.LocalDateTime;

public class DevEventRequest {
    private String developer;
    private String action;
    private LocalDateTime timestamp;
    private String metadata;
    private String projectName;

    // Constructors
    public DevEventRequest() {
    }

    public DevEventRequest(String developer, String action, LocalDateTime timestamp, String metadata, String projectName) {
        this.developer = developer;
        this.action = action;
        this.timestamp = timestamp;
        this.metadata = metadata;
        this.projectName = projectName;
    }

    // Getters and Setters
    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}
