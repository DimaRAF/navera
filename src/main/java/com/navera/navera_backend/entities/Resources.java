package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "resources")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Resources {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resource_id")
    private Long resourceId;

    @ManyToOne
    @JoinColumn(name = "roadmap_topic_id")
    private RoadmapTopics roadmapTopics;

    @Column(name = "title")
    private String title;

    @Column(name = "url")
    private String url;

    @Column(name = "provider")
    private String provider;

    @Column(name = "resource_type")
    private String resourceType;

}
