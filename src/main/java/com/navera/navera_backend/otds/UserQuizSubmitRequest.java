package com.navera.navera_backend.otds;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record UserQuizSubmitRequest(
        @NotEmpty(message = "Answers list cannot be empty")
        List<@Valid UserAnswerRequest> answers
) {
}
