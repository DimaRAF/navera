package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.entities.Choices;

import java.util.List;

public interface ChoicesService {
    List<Choices> findAllByQuestion_QuestionId(Long questionId);
}
