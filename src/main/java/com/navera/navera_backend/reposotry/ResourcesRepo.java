package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.Resources;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourcesRepo extends JpaRepository<Resources, Long> {
    List<Resources> findAllByRoadmapTopics_RoadmapTopicId(Long roadmapTopicsRoadmapTopicId);
}
