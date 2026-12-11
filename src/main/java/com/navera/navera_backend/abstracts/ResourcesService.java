package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.ResourcesResponse;

import java.util.List;

public interface ResourcesService {
    List<ResourcesResponse> findAllByRoadmapTopics_RoadmapTopicId(Long roadmapTopicsId);
}
