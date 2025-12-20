package DevHubTools.dto;

public class ProjectStatsResponse {
    private String projectName;
    private Long eventCount;

    public ProjectStatsResponse() {
    }

    public ProjectStatsResponse(String projectName, Long eventCount) {
        this.projectName = projectName;
        this.eventCount = eventCount;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Long getEventCount() {
        return eventCount;
    }

    public void setEventCount(Long eventCount) {
        this.eventCount = eventCount;
    }
}
