package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.ProgressResponse;

public interface UserProgressService {
    void toggleProgress(Long topicId);

    ProgressResponse getProgressForOneSection(Long roadmapSectionId);

    ProgressResponse getProgressForOneCareerPath(Long careerPathId);
}
