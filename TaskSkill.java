package com.FeedbackService.Pojo;

public class TaskSkill {

    private Long id;
    private Task task;
    private Skill skill;

    public TaskSkill() {}

    public TaskSkill(Long id, Task task, Skill skill) {
        this.id = id;
        this.task = task;
        this.skill = skill;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }
}
