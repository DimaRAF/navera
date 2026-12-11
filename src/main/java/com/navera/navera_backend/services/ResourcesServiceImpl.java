package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.ResourcesService;
import com.navera.navera_backend.otds.ResourcesResponse;
import com.navera.navera_backend.reposotry.ResourcesRepo;
import com.navera.navera_backend.reposotry.RoadmapTopicsRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourcesServiceImpl implements ResourcesService {
    @Autowired
    private ResourcesRepo resourcesRepo;
    @Autowired
    private RoadmapTopicsRepo roadmapTopicsRepo;

    @Override
    public List<ResourcesResponse> findAllByRoadmapTopics_RoadmapTopicId(Long roadmapTopicsId) {
        roadmapTopicsRepo.findById(roadmapTopicsId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Roadmap Topics with this id " + roadmapTopicsId + " not found"));

        List<ResourcesResponse> resource = resourcesRepo.findAllByRoadmapTopics_RoadmapTopicId(roadmapTopicsId).stream().
                map(Resource -> new ResourcesResponse(
                        Resource.getResourceId(),
                        Resource.getTitle(),
                        Resource.getUrl(),
                        Resource.getProvider(),
                        Resource.getResourceType()
                )).toList();
        return resource;
    }
}
