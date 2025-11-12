package com.FeedbackService.dto;
 
public class ManagerGiveFeedbackRequest {
    private Long developerId;
    private Long projectId;
    private int rating;
    private String content;
    private Long taskId;
    
    // Constructors
    public ManagerGiveFeedbackRequest() {}
    
    public ManagerGiveFeedbackRequest(Long developerId, Long projectId, int rating, String content, Long taskId) {
        this.developerId = developerId;
        this.projectId = projectId;
        this.rating = rating;
        this.content = content;
        this.taskId = taskId;
    }
    
    // Getters and Setters
    public Long getDeveloperId() { return developerId; }
    public void setDeveloperId(Long developerId) { this.developerId = developerId; }
    
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
}
 