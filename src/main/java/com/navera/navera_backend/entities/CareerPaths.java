package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "career_paths")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CareerPaths {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "career_path_id")
    private Long careerPathId;

    private String careerName;
    private String description;
    private String icon;
    private String avgSalary;
    private String growthRate;
    private String difficulty;
    private String learningDuration;
    private String jobGrowth;
    private String overview;
    private String marketDemand;
    private boolean isFeatured;


}
