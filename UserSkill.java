package com.FeedbackService.Pojo;


public class UserSkill {

    private Long id;
    private User user;
    private Skill skill;

    public UserSkill() {}

    public UserSkill(Long id, User user, Skill skill) {
        this.id = id;
        this.user = user;
        this.skill = skill;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }
}
