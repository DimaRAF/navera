package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.ChoiceCareerScores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ChoiceCareerScoresRepo extends
        JpaRepository<ChoiceCareerScores, Long> {

    List<ChoiceCareerScores> findByChoice_ChoiceId(Long choiceId);
}
