package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.RoadmapSectionsResponse;

import java.util.List;

public interface RoadmapSectionsService {
    List<RoadmapSectionsResponse> findAllByCareerPath_CareerPathId(Long CareerPathId);
}
