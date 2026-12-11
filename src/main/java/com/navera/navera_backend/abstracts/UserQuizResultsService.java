package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.QuizResultResponse;
import com.navera.navera_backend.otds.UserQuizSubmitRequest;

import java.util.List;

public interface UserQuizResultsService {
    List<QuizResultResponse> submitQuiz(UserQuizSubmitRequest request);

    List<QuizResultResponse> getRecommendedCareerPaths();
}
