package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.entities.QuizAttempts;
import com.navera.navera_backend.entities.Users;

public interface QuizAttemptsService {
    QuizAttempts createAttempt(Users user);
}
