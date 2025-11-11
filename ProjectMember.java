package com.FeedbackService.Pojo;

public class ProjectMember {

    private Long id;
    private Project project;
    private User user;

    public ProjectMember() {}

    public ProjectMember(Long id, Project project, User user) {
        this.id = id;
        this.project = project;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}