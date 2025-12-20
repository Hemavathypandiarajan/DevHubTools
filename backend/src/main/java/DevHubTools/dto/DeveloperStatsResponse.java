package DevHubTools.dto;

public class DeveloperStatsResponse {
    private String developer;
    private Long eventCount;

    public DeveloperStatsResponse() {
    }

    public DeveloperStatsResponse(String developer, Long eventCount) {
        this.developer = developer;
        this.eventCount = eventCount;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public Long getEventCount() {
        return eventCount;
    }

    public void setEventCount(Long eventCount) {
        this.eventCount = eventCount;
    }
}
