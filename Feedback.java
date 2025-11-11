package com.FeedbackService.Entity;


import java.time.LocalDateTime;

import com.FeedbackService.Pojo.*;
import com.FeedbackService.Pojo.User;

import jakarta.persistence.*;

@Entity

public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int rating; // A quantitative rating from 1 to 5

    @Lob
    private String content; // The qualitative text feedback

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // --- The person who GAVE the feedback ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    // --- The person who RECEIVED the feedback (can be null) ---
    // This will be the Developer in the Manager -> Developer case.
    // This will be NULL in the Client -> Project case.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id")
    private User recipient;

    // --- The SUBJECT of the feedback (at least one must be non-null) ---

    // This will be the Project in the Client -> Project case.
    // This will be NULL in the Manager -> Developer/Task case.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    // This will be the Task in the Manager -> Developer/Task case.
    // This can be NULL if the feedback is about the project in general.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id")
    private Task task;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public User getAuthor() {
		return author;
	}

	public void setAuthor(User author) {
		this.author = author;
	}

	public User getRecipient() {
		return recipient;
	}

	public void setRecipient(User recipient) {
		this.recipient = recipient;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public Task getTask() {
		return task;
	}

	public void setTask(Task task) {
		this.task = task;
	}

	public Feedback() {
		super();
		this.id = id;
		this.rating = rating;
		this.content = content;
		this.createdAt = createdAt;
		this.author = author;
		this.recipient = recipient;
		this.project = project;
		this.task = task;
	}

	

}