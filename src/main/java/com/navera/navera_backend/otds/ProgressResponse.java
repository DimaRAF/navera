package com.navera.navera_backend.otds;

public record ProgressResponse(
        int completedTopics,
        int totalTopics,
        double progressPercentage,
        boolean sectionCompleted
) {
}
