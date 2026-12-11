package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "roadmap_topics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoadmapTopics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roadmap_topic_id")
    private Long roadmapTopicId;

    @ManyToOne
    @JoinColumn(name = "roadmap_section_id")
    private RoadmapSections roadmapSection;

    @Column(name = "topic_name")
    private String topicName;

    @Column(name = "description")
    private String description;

    @Column(name = "progress_order")
    private Integer progressOrder;


}
