package DevHubTools.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dev_events")
public class DevEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "developer", nullable = false)
    private String developer;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "metadata")
    private String metadata;

    @Column(name = "project_name", nullable = false)
    private String projectName;

    // 0-arg constructor
    public DevEvent() {
    }

    // full-arg constructor
    public DevEvent(String developer,
                    String action,
                    LocalDateTime timestamp,
                    String metadata,
                    String projectName) {
        this.developer = developer;
        this.action = action;
        this.timestamp = timestamp;
        this.metadata = metadata;
        this.projectName = projectName;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "DevEvent{" +
                "id=" + id +
                ", developer='" + developer + '\'' +
                ", action='" + action + '\'' +
                ", timestamp=" + timestamp +
                ", metadata='" + metadata + '\'' +
                ", projectName='" + projectName + '\'' +
                '}';
    }
}
