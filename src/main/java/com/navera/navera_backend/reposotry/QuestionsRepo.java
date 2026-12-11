package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


//5 annotations
@Repository
//4 extends
public interface QuestionsRepo extends JpaRepository<Questions, Long> {
}
