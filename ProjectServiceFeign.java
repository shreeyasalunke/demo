package com.FeedbackService.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
@FeignClient(name = "PROJECT-SERVICE", path = "/api/projects")
public interface ProjectServiceFeign {
    
    @GetMapping("/{projectId}/exists")
    Boolean projectExists(@PathVariable Long projectId);
    
    @GetMapping("/{projectId}/title")
    String getProjectTitle(@PathVariable Long projectId);
    
    @GetMapping("/{projectId}/is-manager/{managerId}")
    Boolean isManagerOfProject(@PathVariable Long projectId, @PathVariable Long managerId);
}
