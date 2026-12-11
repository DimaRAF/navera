package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CareerPathCreate(
        @NotNull(message = "career_name is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String career_name, String description, String icon,
        String avg_salary, String growth_rate, String difficulty,
        String learning_duration, String job_growth, String overview,
        String market_demand, boolean is_featured) {

}
