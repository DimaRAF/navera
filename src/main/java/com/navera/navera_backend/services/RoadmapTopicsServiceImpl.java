package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.RoadmapTopicsService;
import com.navera.navera_backend.otds.RoadmapTopicsResponse;
import com.navera.navera_backend.reposotry.RoadmapSectionsRepo;
import com.navera.navera_backend.reposotry.RoadmapTopicsRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoadmapTopicsServiceImpl implements RoadmapTopicsService {
    @Autowired
    private RoadmapTopicsRepo roadmapTopicsRepo;

    @Autowired
    private RoadmapSectionsRepo roadmapSectionsRepo;

    @Override
    public List<RoadmapTopicsResponse> findAllByRoadmapSection(Long roadmapSectionId) {
        roadmapSectionsRepo.findById(roadmapSectionId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Roadmap Section with this id " + roadmapSectionId + " not found"));

        List<RoadmapTopicsResponse> topic = roadmapTopicsRepo.findAllByRoadmapSection_RoadmapSectionId(roadmapSectionId).stream().
                map(Topic -> new RoadmapTopicsResponse(
                        Topic.getRoadmapTopicId(),
                        Topic.getTopicName(),
                        Topic.getDescription(),
                        Topic.getProgressOrder()
                )).toList();
        return topic;
    }
}
