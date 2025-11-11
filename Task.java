package com.FeedbackService.Pojo;

//package com.FeedbackService.Pojo;

import java.time.LocalDate;
import java.util.List;

import com.FeedbackService.Enums.TaskStatus;

public class Task {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;

    private Project project;
    private User manager; // Role = Manager
    private List<UserTask> assignedDevelopers;
    private List<TaskSkill> requiredSkills;

    public Task() {}

    public Task(Long id, String title, String description, TaskStatus status, LocalDate dueDate,
                Project project, User manager, List<UserTask> assignedDevelopers, List<TaskSkill> requiredSkills) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
        this.project = project;
        this.manager = manager;
        this.assignedDevelopers = assignedDevelopers;
        this.requiredSkills = requiredSkills;
    }

    public TaskStatus getStatus() {
        if (status != TaskStatus.COMPLETED && status != TaskStatus.INREVIEW
                && dueDate != null && dueDate.isBefore(LocalDate.now())) {
            return status;
        }
        return status;
    }

    public void setStatus(TaskStatus status) {
        if (status != TaskStatus.COMPLETED && status != TaskStatus.INREVIEW
                && dueDate != null && dueDate.isBefore(LocalDate.now())) {
            this.status = TaskStatus.OVERDUE;
        } else {
            this.status = status;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }

    public List<UserTask> getAssignedDevelopers() { return assignedDevelopers; }
    public void setAssignedDevelopers(List<UserTask> assignedDevelopers) { this.assignedDevelopers = assignedDevelopers; }

    public List<TaskSkill> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<TaskSkill> requiredSkills) { this.requiredSkills = requiredSkills; }
}
