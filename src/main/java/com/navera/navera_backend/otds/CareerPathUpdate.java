package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CareerPathUpdate(
        @NotNull(message = "career_name is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String career_name,
        String avg_salary,
        String job_growth,
        boolean is_featured) {
}
