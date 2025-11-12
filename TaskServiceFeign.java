package com.FeedbackService.FeignClient;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
@FeignClient(name = "TASK-SERVICE", path = "/api/tasks")
public interface TaskServiceFeign {
    
    @GetMapping("/{taskId}/exists")
    Boolean taskExists(@PathVariable Long taskId);
    
    @GetMapping("/{taskId}/is-assigned/{developerId}")
    Boolean isDeveloperAssignedToTask(@PathVariable Long taskId, @PathVariable Long developerId);
}