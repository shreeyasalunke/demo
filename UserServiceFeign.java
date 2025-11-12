package com.FeedbackService.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
@FeignClient(name = "USER-SERVICE", path = "/api/users")
public interface UserServiceFeign {
    
    @GetMapping("/{userId}/exists")
    Boolean userExists(@PathVariable Long userId);
    
    @GetMapping("/{userId}/role")
    String getUserRole(@PathVariable Long userId);
    
    @GetMapping("/{userId}/name")
    String getUserName(@PathVariable Long userId);
}