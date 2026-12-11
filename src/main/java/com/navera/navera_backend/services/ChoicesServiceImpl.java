package com.navera.navera_backend.services;


import com.navera.navera_backend.abstracts.ChoicesService;
import com.navera.navera_backend.entities.Choices;
import com.navera.navera_backend.reposotry.ChoicesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChoicesServiceImpl implements ChoicesService {

    @Autowired
    private ChoicesRepo choicesRepo;

    @Override
    public List<Choices> findAllByQuestion_QuestionId(Long questionId) {
        return choicesRepo.findAllByQuestion_QuestionId(questionId);
    }
}
