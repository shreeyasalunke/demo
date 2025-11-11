package com.FeedbackService.Pojo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.FeedbackService.Enums.ProjectStatus;

public class Project {

    private Long id;
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private User client;
    private User manager;
    private Set<ProjectMember> members = new HashSet<>();
    private Set<Task> tasks = new HashSet<>();

    public Project() {}

    public void setStatus(ProjectStatus status) {
        if (status != ProjectStatus.COMPLETED && this.status != ProjectStatus.ONHOLD
                && endDate != null && endDate.isBefore(LocalDate.now())) {
            this.status = ProjectStatus.DELAYED;
        } else {
            this.status = status;
        }
    }

    public ProjectStatus getStatus() {
        if (this.status != ProjectStatus.COMPLETED && this.status != ProjectStatus.ONHOLD
                && endDate != null && endDate.isBefore(LocalDate.now())) {
            return ProjectStatus.DELAYED;
        }
        return this.status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Project project = (Project) o;
        return id != null && Objects.equals(id, project.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public User getClient() { return client; }
    public void setClient(User client) { this.client = client; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }

    public Set<ProjectMember> getMembers() { return members; }
    public void setMembers(Set<ProjectMember> members) { this.members = members; }

    public Set<Task> getTasks() { return tasks; }
    public void setTasks(Set<Task> tasks) { this.tasks = tasks; }
}