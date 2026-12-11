package com.navera.navera_backend.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "choice_career_scores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChoiceCareerScores {
    @Id
    private Long choiceCareerScoresId;


    @ManyToOne
    @JoinColumn(name = "choice_id")
    private Choices choice;

    @ManyToOne
    @JoinColumn(name = "career_path_id")
    private CareerPaths careerPath;

    private int score;

}
