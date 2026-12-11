package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.QuizAttemptsService;
import com.navera.navera_backend.entities.QuizAttempts;
import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.reposotry.QuizAttemptsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class QuizAttemptsServiceImpl implements QuizAttemptsService {

    @Autowired
    private QuizAttemptsRepo quizAttemptsRepo;

    @Transactional
    @Override
    public QuizAttempts createAttempt(Users user) {

        Integer nextAttempt = 1;

        QuizAttempts lastAttempt =
                quizAttemptsRepo
                        .findTopByUser_UserIdOrderByAttemptNumberDesc(
                                user.getUserId()
                        )
                        .orElse(null);

        if (lastAttempt != null) {
            nextAttempt =
                    lastAttempt.getAttemptNumber() + 1;
        }

        QuizAttempts attempt =
                new QuizAttempts();

        attempt.setUser(user);
        attempt.setAttemptNumber(
                nextAttempt
        );
        attempt.setCreatedAt(
                LocalDateTime.now()
        );

        return quizAttemptsRepo.save(
                attempt
        );
    }
}

