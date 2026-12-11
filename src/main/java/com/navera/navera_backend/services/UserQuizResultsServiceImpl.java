package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.QuizAttemptsService;
import com.navera.navera_backend.abstracts.UserAnswersService;
import com.navera.navera_backend.abstracts.UserQuizResultsService;
import com.navera.navera_backend.entities.*;
import com.navera.navera_backend.otds.QuizResultResponse;
import com.navera.navera_backend.otds.UserAnswerRequest;
import com.navera.navera_backend.otds.UserQuizSubmitRequest;
import com.navera.navera_backend.reposotry.*;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserQuizResultsServiceImpl implements UserQuizResultsService {

    @Autowired
    private QuizAttemptsService quizAttemptsService;

    @Autowired
    private UserAnswersService userAnswersService;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private ChoiceCareerScoresRepo choiceCareerScoresRepo;

    @Autowired
    private CareerPathRepo careerPathRepo;

    @Autowired
    private UserQuizResultsRepo userQuizResultsRepo;

    @Autowired
    private QuizAttemptsRepo quizAttemptsRepo;

    @Transactional
    @Override
    public List<QuizResultResponse> submitQuiz(UserQuizSubmitRequest request) {
        // Validation
        userAnswersService.validateAnswers(request);
        // Current User
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Users user = usersRepo.findOneByUsername(username)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("User not found"));
        // Create Attempt
        QuizAttempts attempt = quizAttemptsService.createAttempt(user);
        // Save Answers
        userAnswersService.saveAnswers(request, attempt);

        // Calculate Scores
        Map<Long, Integer> careerScores = new HashMap<>();

        for (UserAnswerRequest answer : request.answers()) {
            List<ChoiceCareerScores> scores = choiceCareerScoresRepo.findByChoice_ChoiceId(answer.choiceId());

            for (ChoiceCareerScores score : scores) {
                Long careerPathId = score.getCareerPath().getCareerPathId();
                careerScores.merge(careerPathId, score.getScore(), Integer::sum);
            }
        }
        // Top Results
        List<Map.Entry<Long, Integer>> sortedResults = careerScores.entrySet().stream()
                .sorted(Map.Entry.<Long, Integer>comparingByValue().reversed())
                .limit(4)
                .toList();
        int highestScore = sortedResults.get(0).getValue();
        // Save Quiz Results
        int rank = 1;
        for (Map.Entry<Long, Integer> result : sortedResults) {
            CareerPaths careerPath = careerPathRepo.findById(result.getKey()).orElseThrow(() ->
                    CustomResonseException.ResourseNotFound("Career path not found"));
            int percentage = (result.getValue() * 100) / highestScore;

            UserQuizResults quizResult = new UserQuizResults();

            quizResult.setQuizAttempt(attempt);
            quizResult.setCareerPath(careerPath);
            quizResult.setScore(result.getValue());
            quizResult.setMatchPercentage(percentage);
            quizResult.setRankOrder(rank++);

            userQuizResultsRepo.save(quizResult);
        }
        // Career Names
        Map<Long, String> careerNames = careerPathRepo.findAll()
                .stream()
                .collect(Collectors.toMap(CareerPaths::getCareerPathId, CareerPaths::getCareerName));
        // Response
        return sortedResults.stream()
                .map(entry ->
                        new QuizResultResponse(careerNames.get(entry.getKey()),
                                entry.getValue(), (entry.getValue() * 100) / highestScore))
                .toList();
    }

    @Override
    public List<QuizResultResponse> getRecommendedCareerPaths() {
        // Current User
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        Users user = usersRepo.findOneByUsername(username)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("User not found"));

        QuizAttempts latestAttempt =
                quizAttemptsRepo
                        .findTopByUser_UserIdOrderByAttemptNumberDesc(
                                user.getUserId()
                        )
                        .orElseThrow(() ->
                                CustomResonseException
                                        .ResourseNotFound(
                                                "No quiz attempts found"
                                        )
                        );

        return userQuizResultsRepo
                .findByQuizAttempt_QuizAttemptIdOrderByRankOrderAsc(
                        latestAttempt.getQuizAttemptId()
                )
                .stream()
                .map(result ->
                        new QuizResultResponse(
                                result.getCareerPath()
                                        .getCareerName(),
                                result.getScore(),
                                result.getMatchPercentage()
                        )
                )
                .toList();
    }
}
