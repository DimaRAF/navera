package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.UserQuizResults;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserQuizResultsRepo extends JpaRepository<UserQuizResults, Long> {
    List<UserQuizResults> findByQuizAttempt_QuizAttemptIdOrderByRankOrderAsc(Long quizAttemptId);


}
