package com.FeedbackService.Service;

import com.FeedbackService.Entity.Feedback;
import com.FeedbackService.Pojo.User;
import com.FeedbackService.Pojo.Project;
import com.FeedbackService.Pojo.Task;
import com.FeedbackService.dto.*;
import com.FeedbackService.Repository.FeedbackRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    @Autowired
    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Client gives feedback on project
    public FeedbackResponse giveClientFeedback(User client, Project project, FeedbackData feedbackData) {
        Feedback feedback = new Feedback();
        feedback.setRating(feedbackData.getRating());
        feedback.setContent(feedbackData.getContent());
        feedback.setAuthor(client);
        feedback.setRecipient(null); // No recipient for project feedback
        feedback.setProject(project);
        feedback.setTask(null); // Not task-specific

        Feedback saved = feedbackRepository.save(feedback);
        return mapToResponse(saved);
    }

    // Manager gives feedback to developer
    public FeedbackResponse giveManagerFeedback(User manager, User developer, Project project, Task task, ManagerGiveFeedbackRequest request) {
        Feedback feedback = new Feedback();
        feedback.setRating(request.getRating());
        feedback.setContent(request.getContent());
        feedback.setAuthor(manager);
        feedback.setRecipient(developer);
        feedback.setProject(project);
        feedback.setTask(task);

        Feedback saved = feedbackRepository.save(feedback);
        return mapToResponse(saved);
    }

    // Get feedback history for a user (received)
    public List<FeedbackHistoryDto> getFeedbackHistory(User user) {
        List<Feedback> feedbacks = feedbackRepository.findByRecipient(user);
        return feedbacks.stream()
                .map(FeedbackHistoryDto::new)
                .collect(Collectors.toList());
    }

    // Get all feedback for a project
    public List<FeedbackResponse> getProjectFeedbacks(Project project) {
        List<Feedback> feedbacks = feedbackRepository.findByProject(project);
        return feedbacks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get feedbacks given by a user
    public List<FeedbackResponse> getFeedbacksGivenByUser(User user) {
        List<Feedback> feedbacks = feedbackRepository.findByAuthor(user);
        return feedbacks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Helper method to map Feedback to FeedbackResponse
    private FeedbackResponse mapToResponse(Feedback feedback) {
        FeedbackResponse response = new FeedbackResponse();
        response.setId(feedback.getId());
        response.setRating(feedback.getRating());
        response.setContent(feedback.getContent());
        response.setCreatedAt(feedback.getCreatedAt());

        if (feedback.getAuthor() != null) {
            response.setAuthorId(feedback.getAuthor().getId());
            response.setAuthorName(feedback.getAuthor().getName());
        }

        if (feedback.getRecipient() != null) {
            response.setRecipientId(feedback.getRecipient().getId());
            response.setRecipientName(feedback.getRecipient().getName());
        }

        if (feedback.getProject() != null) {
            response.setProjectId(feedback.getProject().getId());
            response.setProjectTitle(feedback.getProject().getTitle());
        }

        if (feedback.getTask() != null) {
            response.setTaskId(feedback.getTask().getId());
            response.setTaskTitle(feedback.getTask().getTitle());
        }

        return response;
    }
}