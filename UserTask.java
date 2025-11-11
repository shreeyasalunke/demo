package com.FeedbackService.Pojo;


public class UserTask {

    private Long id;
    private User developer;
    private Task task;

    public UserTask() {}

    public UserTask(Long id, User developer, Task task) {
        this.id = id;
        this.developer = developer;
        this.task = task;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getDeveloper() {
        return developer;
    }

    public void setDeveloper(User developer) {
        this.developer = developer;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}