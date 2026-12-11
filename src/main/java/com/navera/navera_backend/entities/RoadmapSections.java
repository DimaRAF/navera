package com.navera.navera_backend.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "roadmap_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapSections {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roadmap_section_id")
    private Long roadmapSectionId;

    @ManyToOne
    @JoinColumn(name = "career_path_id")
    private CareerPaths careerPath;

    @Column(name = "title")
    private String title;

    @Column(name = "level")
    private String level;

    @Column(name = "description")
    private String description;


    @Column(name = "display_order")
    private Integer displayOrder;
}
