package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.UserQuizResultsService;
import com.navera.navera_backend.otds.QuizResultResponse;
import com.navera.navera_backend.shared.GlobaleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/quiz-results")
public class UserQuizResultsController {
    @Autowired
    private UserQuizResultsService userQuizResultsService;

    @GetMapping("/recommended-career-paths")
    public ResponseEntity<GlobaleResponse<List<QuizResultResponse>>> getRecommendedCareerPaths() {
        List<QuizResultResponse> response = userQuizResultsService.getRecommendedCareerPaths();
        return new ResponseEntity<>(new GlobaleResponse<>(response), HttpStatus.OK);
    }
}
