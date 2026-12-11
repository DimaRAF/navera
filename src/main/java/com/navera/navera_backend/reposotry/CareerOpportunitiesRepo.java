package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.CareerOpportunities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CareerOpportunitiesRepo extends JpaRepository<CareerOpportunities, Long> {
    List<CareerOpportunities> findAllByCareerPath_CareerPathId(Long careerPathCareerPathId);
}
