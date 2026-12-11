package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.UserAnswersService;
import com.navera.navera_backend.entities.Choices;
import com.navera.navera_backend.entities.Questions;
import com.navera.navera_backend.entities.QuizAttempts;
import com.navera.navera_backend.entities.UserAnswers;
import com.navera.navera_backend.otds.UserAnswerRequest;
import com.navera.navera_backend.otds.UserQuizSubmitRequest;
import com.navera.navera_backend.reposotry.ChoicesRepo;
import com.navera.navera_backend.reposotry.QuestionsRepo;
import com.navera.navera_backend.reposotry.UserAnswersRepo;
import com.navera.navera_backend.reposotry.UsersRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserAnswersServiceImpl implements UserAnswersService {

    @Autowired
    private UserAnswersRepo userAnswersRepo;

    @Autowired
    private QuestionsRepo questionsRepo;

    @Autowired
    private ChoicesRepo choicesRepo;

    @Autowired
    private UsersRepo usersRepo;

    @Transactional
    @Override
    public void validateAnswers(UserQuizSubmitRequest request) {


        Set<Long> questionIds = new HashSet<>();
        Map<Long, Questions> questionsCache = new HashMap<>();
        Map<Long, Choices> choicesCache = new HashMap<>();

        // 1. Validate answers
        for (UserAnswerRequest answer : request.answers()) {

            if (!questionIds.add(answer.questionId())) {
                throw CustomResonseException.BadRequest("Question " + answer.questionId() + " answered twice");
            }

            Questions question = questionsRepo.findById(answer.questionId())
                    .orElseThrow(() -> CustomResonseException.ResourseNotFound("Question " + answer.questionId() + " not found"));

            Choices choice = choicesRepo.findById(answer.choiceId())
                    .orElseThrow(() -> CustomResonseException.BadRequest("Choice " + answer.choiceId() + " not found"));

            questionsCache.put(answer.questionId(), question);
            choicesCache.put(answer.choiceId(), choice);

            Long actualQuestionId = choice.getQuestion().getQuestionId();

            if (!actualQuestionId.equals(answer.questionId())) {
                throw CustomResonseException.BadRequest("Choice " + answer.choiceId() + " does not belong to question " + answer.questionId());
            }
        }

        // 2. Check missing questions
        Set<Long> answeredQuestionIds = request.answers().stream()
                .map(UserAnswerRequest::questionId)
                .collect(Collectors.toSet());

        List<Long> missingQuestionIds = questionsRepo.findAll().stream()
                .map(Questions::getQuestionId)
                .filter(id -> !answeredQuestionIds.contains(id))
                .toList();

        if (!missingQuestionIds.isEmpty()) {
            throw CustomResonseException.BadRequest("Missing questions: " + missingQuestionIds);
        }
    }

    @Transactional
    @Override
    public void saveAnswers(UserQuizSubmitRequest request, QuizAttempts attempt) {
        for (UserAnswerRequest answer : request.answers()) {
            UserAnswers userAnswer = new UserAnswers();

            userAnswer.setQuizAttempt(attempt);
            userAnswer.setQuestion(questionsRepo.findById(answer.questionId()).orElseThrow());
            userAnswer.setChoice(choicesRepo.findById(answer.choiceId()).orElseThrow());

            userAnswersRepo.save(userAnswer);
        }
    }
}
