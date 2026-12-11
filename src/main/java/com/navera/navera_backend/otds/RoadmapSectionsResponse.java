package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record RoadmapSectionsResponse(
        @NotNull
        Long roadmapSectionId,
        @NotNull
        String description,
        @NotNull
        String title,
        @NotNull
        String level,
        @NotNull
        Integer displayOrder) {
}
