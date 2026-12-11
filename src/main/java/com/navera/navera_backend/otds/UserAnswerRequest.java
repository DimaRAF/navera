package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record UserAnswerRequest(
        @NotNull(message = "questionId is required")
        Long questionId,
        @NotNull(message = "choiceId is required")
        Long choiceId) {
}
