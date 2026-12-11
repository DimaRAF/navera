package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record RoadmapTopicsResponse(
        @NotNull
        Long roadmapTopicId,
        @NotNull
        String topicName,
        @NotNull
        String description,
        @NotNull
        Integer progressOrder

) {
}
