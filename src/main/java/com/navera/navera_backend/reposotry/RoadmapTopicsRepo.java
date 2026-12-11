package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.RoadmapTopics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoadmapTopicsRepo extends JpaRepository<RoadmapTopics, Long> {
    List<RoadmapTopics> findAllByRoadmapSection_RoadmapSectionId(Long roadmapSectionRoadmapSectionId);

    long countByRoadmapSection_RoadmapSectionId(Long roadmapSectionId);

    long countByRoadmapSection_CareerPath_CareerPathId(
            Long careerPathId
    );
}
