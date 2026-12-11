package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "quiz_attempts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuizAttempts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_attempt_id")
    private Long quizAttemptId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    @Column(name = "attempt_number")
    private int attemptNumber;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}
