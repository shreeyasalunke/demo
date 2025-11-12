package com.FeedbackService.dto;

import com.FeedbackService.Entity.Feedback;

public class FeedbackHistoryDto {
   private Long id;
   private String subject;
   private int rating;
   private String content;
   
   public FeedbackHistoryDto() {}
   
   public FeedbackHistoryDto(Feedback feedback) {
       this.id = feedback.getId();
       this.rating = feedback.getRating();
       this.content = feedback.getContent();
       
       // Now we can directly access the objects
       if (feedback.getProject() != null) {
           this.subject = feedback.getProject().getTitle(); // Direct object access
       } else if (feedback.getTask() != null) {
           this.subject = "Task: " + feedback.getTask().getTitle(); // Direct object access
       } else {
           this.subject = "General Feedback";
       }
   }
   
   // Getters and Setters
   public Long getId() { return id; }
   public void setId(Long id) { this.id = id; }
   
   public String getSubject() { return subject; }
   public void setSubject(String subject) { this.subject = subject; }
   
   public int getRating() { return rating; }
   public void setRating(int rating) { this.rating = rating; }
   
   public String getContent() { return content; }
   public void setContent(String content) { this.content = content; }
}
