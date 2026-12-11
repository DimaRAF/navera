package com.navera.navera_backend.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_quiz_results")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserQuizResults {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_quiz_results_id")
    private Long userQuizResultsId;

    @ManyToOne
    @JoinColumn(name = "career_path_id")
    private CareerPaths careerPath;

    @Column(name = "score")
    private Integer score;

    @Column(name = "match_percentage")
    private Integer matchPercentage;

    @Column(name = "rank_order")
    private Integer rankOrder;

    @ManyToOne
    @JoinColumn(name = "quiz_attempt_id")
    private QuizAttempts quizAttempt;
}
