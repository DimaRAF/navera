package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserProgressRepo extends JpaRepository<UserProgress, Long> {
    Optional<UserProgress> findOneByUser_UserIdAndRoadmapTopic_RoadmapTopicId(UUID userId, Long topicId);

    long countByUser_UserIdAndRoadmapTopic_RoadmapSection_RoadmapSectionIdAndCompletedTrue(UUID userId, Long roadmapSectionId);

    long countByUser_UserIdAndRoadmapTopic_RoadmapSection_CareerPath_CareerPathIdAndCompletedTrue(
            UUID userId,
            Long careerPathId
    );
}
