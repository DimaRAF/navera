package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.RoadmapSectionsService;
import com.navera.navera_backend.otds.RoadmapSectionsResponse;
import com.navera.navera_backend.reposotry.CareerPathRepo;
import com.navera.navera_backend.reposotry.RoadmapSectionsRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoadmapSectionsServiceImpl implements RoadmapSectionsService {
    @Autowired
    private RoadmapSectionsRepo roadmapSectionsRepo;

    @Autowired
    private CareerPathRepo careerPathRepo;

    @Override
    public List<RoadmapSectionsResponse> findAllByCareerPath_CareerPathId(Long CareerPathId) {
        careerPathRepo.findById(CareerPathId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Career path with this id " + CareerPathId + " not found"));

        List<RoadmapSectionsResponse> roadmapSectionsResponse = roadmapSectionsRepo.findAllByCareerPath_CareerPathId(CareerPathId).stream()
                .map(roadmapSection -> new RoadmapSectionsResponse(
                        roadmapSection.getRoadmapSectionId(),
                        roadmapSection.getTitle(),
                        roadmapSection.getLevel(),
                        roadmapSection.getDescription(),
                        roadmapSection.getDisplayOrder()

                ))
                .toList();
        return roadmapSectionsResponse;
    }
}
