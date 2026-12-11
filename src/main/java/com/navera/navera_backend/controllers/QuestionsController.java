package com.navera.navera_backend.controllers;


import com.navera.navera_backend.abstracts.QuestionsService;
import com.navera.navera_backend.abstracts.UserQuizResultsService;
import com.navera.navera_backend.entities.Questions;
import com.navera.navera_backend.otds.QuizResultResponse;
import com.navera.navera_backend.otds.UserQuizSubmitRequest;
import com.navera.navera_backend.shared.GlobaleResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//3 annotations
@RestController
@RequestMapping("/questions")
public class QuestionsController {

    //11 dependency injection
    @Autowired
    private QuestionsService questionsService;
    @Autowired
    private UserQuizResultsService userQuizResultsService;

    //12 annotations
    @GetMapping
    public ResponseEntity<GlobaleResponse<List<Questions>>> findALL() {
        //13 use the Service
        List<Questions> questions = questionsService.findAll();
        //14 return the response to the client
        return new ResponseEntity<GlobaleResponse<List<Questions>>>(new GlobaleResponse<>(questions), HttpStatus.OK);

    }

    //15 annotations with the path
    @GetMapping("/{questionId}")
    public ResponseEntity<GlobaleResponse<Questions>> findOne(@PathVariable Long questionId) {
        //16 use the Service
        Questions question = questionsService.findOne(questionId);
        //17 return the response to the client
        return new ResponseEntity<>(new GlobaleResponse<>(question), HttpStatus.OK);

    }


    @PostMapping("/submit")
    public ResponseEntity<GlobaleResponse<List<QuizResultResponse>>> submitQuiz(
            @Valid @RequestBody UserQuizSubmitRequest request) {
        List<QuizResultResponse> topCareerPaths = userQuizResultsService.submitQuiz(request);
        return new ResponseEntity<>(new GlobaleResponse<>(topCareerPaths), HttpStatus.OK);
    }
}
