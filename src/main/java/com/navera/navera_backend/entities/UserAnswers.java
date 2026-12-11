package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_answers")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserAnswers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_answer_id")
    private Long userAnswerId;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Questions question;

    @ManyToOne
    @JoinColumn(name = "choice_id")
    private Choices choice;


    @ManyToOne
    @JoinColumn(name = "quiz_attempt_id")
    private QuizAttempts quizAttempt;
}
