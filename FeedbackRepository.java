package com.FeedbackService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FeedbackService.Entity.Feedback;
import com.FeedbackService.Pojo.Task;
import com.FeedbackService.Pojo.User;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
	List<Feedback> findByAuthor(User author);
    List<Feedback> findByRecipient(User recipient);
    List<Feedback> findByTask(Task task);
}
