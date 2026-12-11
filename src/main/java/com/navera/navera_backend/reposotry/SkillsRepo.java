package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.Skills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SkillsRepo extends JpaRepository<Skills, Long> {
    List<Skills> findAllByCareerPath_CareerPathId(Long careerPathCareerPathId);
}
