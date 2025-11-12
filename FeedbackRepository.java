package com.FeedbackService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.FeedbackService.Entity.Feedback;
import com.FeedbackService.Pojo.User;
import com.FeedbackService.Pojo.Project;
import com.FeedbackService.Pojo.Task;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByAuthor(User author);

    List<Feedback> findByRecipient(User recipient);

    List<Feedback> findByTask(Task task);

    List<Feedback> findByProject(Project project); // Use Project object directly

    List<Feedback> findByAuthorId(Long authorId); // Optional if you need ID-based queries
}
