package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.entities.QuizAttempts;
import com.navera.navera_backend.otds.UserQuizSubmitRequest;

public interface UserAnswersService {
    void validateAnswers(UserQuizSubmitRequest request);

    void saveAnswers(UserQuizSubmitRequest request, QuizAttempts attempt);
}
