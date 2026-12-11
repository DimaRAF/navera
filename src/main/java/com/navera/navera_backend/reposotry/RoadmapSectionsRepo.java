package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.RoadmapSections;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoadmapSectionsRepo extends JpaRepository<RoadmapSections, Long> {
    List<RoadmapSections> findAllByCareerPath_CareerPathId(Long careerPathCareerPathId);
}
