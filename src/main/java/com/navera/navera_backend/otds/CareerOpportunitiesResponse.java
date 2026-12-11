package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record CareerOpportunitiesResponse(
        @NotNull
        Long careerOpportunityId,
        @NotNull
        String title
) {
}
