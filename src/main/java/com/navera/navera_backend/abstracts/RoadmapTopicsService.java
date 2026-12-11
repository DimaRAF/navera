package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.RoadmapTopicsResponse;

import java.util.List;

public interface RoadmapTopicsService {
    List<RoadmapTopicsResponse> findAllByRoadmapSection(Long roadmapSectionId);

}
