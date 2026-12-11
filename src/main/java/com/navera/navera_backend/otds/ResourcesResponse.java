package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record ResourcesResponse(
        @NotNull
        Long resourceId,
        @NotNull
        String title,
        @NotNull
        String url,
        @NotNull
        String provider,
        @NotNull
        String resourceType
) {
}
