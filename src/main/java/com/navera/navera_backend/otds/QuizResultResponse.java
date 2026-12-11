package com.navera.navera_backend.otds;

public record QuizResultResponse(
        String careerName,
        Integer score,
        Integer matchPercentage) {
}
