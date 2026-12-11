package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_progress")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_progress_id")
    private Long userProgressId;

    @ManyToOne
    @JoinColumn(name = "roadmap_topic_id")
    private RoadmapTopics roadmapTopic;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "completed")
    private boolean completed;
}
