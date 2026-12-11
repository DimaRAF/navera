package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.QuestionsService;
import com.navera.navera_backend.entities.Questions;
import com.navera.navera_backend.reposotry.QuestionsRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


//8 annotation
@Service
public class QuestionsServiceImpl implements QuestionsService {

    //9 data injection
    @Autowired
    private QuestionsRepo questionsRepo;


    //7 implements the methods

    @Override
    public Questions findOne(Long questionId) {
        //10 use the repo
        Questions question = questionsRepo.findById(questionId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("the question with this id " + questionId + " is not found."));
        return question;
    }


    @Override
    public List<Questions> findAll() {
        //10 use the repo
        return questionsRepo.findAll();
    }


}