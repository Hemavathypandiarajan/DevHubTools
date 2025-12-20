package DevHubTools.dto;

public class ActionCountResponse {
    private String action;
    private Long count;

    // Constructors
    public ActionCountResponse() {
    }

    public ActionCountResponse(String action, Long count) {
        this.action = action;
        this.count = count;
    }

    // Getters and Setters
    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
