package com.FeedbackService.Controller;
import com.FeedbackService.dto.*;
import com.FeedbackService.Service.FeedbackService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {
    
    private final FeedbackService feedbackService;
    
    // Client gives feedback on project
    @PostMapping("/client/{clientId}/project")
    public ResponseEntity<FeedbackResponse> giveClientFeedback(
            @PathVariable Long clientId,
            @RequestBody FeedbackData feedbackData) {
        return ResponseEntity.ok(feedbackService.giveClientFeedback(clientId, feedbackData));
    }
    
    // Manager gives feedback to developer
    @PostMapping("/manager/{managerId}/developer")
    public ResponseEntity<FeedbackResponse> giveManagerFeedback(
            @PathVariable Long managerId,
            @RequestBody ManagerGiveFeedbackRequest request) {
        return ResponseEntity.ok(feedbackService.giveManagerFeedback(managerId, request));
    }
    
    // Get feedback history for a user (feedback they received)
    @GetMapping("/user/{userId}/history")
    public ResponseEntity<List<FeedbackHistoryDto>> getFeedbackHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(feedbackService.getFeedbackHistory(userId));
    }
    
    // Get all feedback for a project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<FeedbackResponse>> getProjectFeedbacks(@PathVariable Long projectId) {
        return ResponseEntity.ok(feedbackService.getProjectFeedbacks(projectId));
    }
    
    // Get feedback given by a user
    @GetMapping("/user/{userId}/given")
    public ResponseEntity<List<FeedbackResponse>> getFeedbacksGivenByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(feedbackService.getFeedbacksGivenByUser(userId));
    }
}
 
