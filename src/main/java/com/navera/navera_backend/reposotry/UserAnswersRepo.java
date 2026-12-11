package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.UserAnswers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAnswersRepo extends JpaRepository<UserAnswers, Long> {
    List<UserAnswers> findByQuizAttempt_QuizAttemptId(Long quizAttemptId);
}
