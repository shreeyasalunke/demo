package com.FeedbackService.dto;
 
public class FeedbackData {
    private Long projectId;
    private int rating;
    private String content;
    
    // Constructors
    public FeedbackData() {}
    
    public FeedbackData(Long projectId, int rating, String content) {
        this.projectId = projectId;
        this.rating = rating;
        this.content = content;
    }
    
    // Getters and Setters
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
 