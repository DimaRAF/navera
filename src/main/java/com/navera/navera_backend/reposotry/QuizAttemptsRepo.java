package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.QuizAttempts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuizAttemptsRepo extends JpaRepository<QuizAttempts, Long> {
    Optional<QuizAttempts> findTopByUser_UserIdOrderByAttemptNumberDesc(UUID userId);
}
