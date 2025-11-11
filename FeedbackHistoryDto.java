package com.FeedbackService.dto;

import com.FeedbackService.Entity.Feedback;

public class FeedbackHistoryDto {
	private Long id;
    private String subject;
    private int rating;
    private String content;
    
    public FeedbackHistoryDto(Feedback newFeedback) {
    	id = newFeedback.getId();
    	subject = newFeedback.getProject().getTitle();
    	rating = newFeedback.getRating();
    	content = newFeedback.getContent();
    }
}
