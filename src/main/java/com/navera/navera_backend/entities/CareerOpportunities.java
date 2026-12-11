package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "career_opportunities")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CareerOpportunities {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "career_opportunities_id")
    private Long careerOpportunitieId;

    @ManyToOne
    @JoinColumn(name = "career_path_id")
    private CareerPaths careerPath;

    @Column(name = "title")
    private String title;

}
