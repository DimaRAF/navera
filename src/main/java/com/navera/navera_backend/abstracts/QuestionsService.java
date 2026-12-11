package com.navera.navera_backend.abstracts;


import com.navera.navera_backend.entities.Questions;

import java.util.List;

//6 methods
public interface QuestionsService {

    Questions findOne(Long questionId);

    List<Questions> findAll();


}
