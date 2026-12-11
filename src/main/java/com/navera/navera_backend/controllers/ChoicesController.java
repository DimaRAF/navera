package com.navera.navera_backend.controllers;


import com.navera.navera_backend.abstracts.ChoicesService;
import com.navera.navera_backend.entities.Choices;
import com.navera.navera_backend.shared.GlobaleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/choices")
public class ChoicesController {

    @Autowired
    private ChoicesService choicesService;

    @GetMapping("/{questionId}")
    public ResponseEntity<GlobaleResponse<List<Choices>>> findAllByQuestionId(
            @PathVariable Long questionId) {
        //13 use the Service
        List<Choices> choices = choicesService.findAllByQuestion_QuestionId(questionId);
        //14 return the response to the client
        return new ResponseEntity<>(new GlobaleResponse<>(choices), HttpStatus.OK);

    }
}
