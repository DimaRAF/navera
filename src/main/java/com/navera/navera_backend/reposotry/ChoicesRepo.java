package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.Choices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChoicesRepo extends JpaRepository<Choices, Long> {
    List<Choices> findAllByQuestion_QuestionId(Long questionId);
}
