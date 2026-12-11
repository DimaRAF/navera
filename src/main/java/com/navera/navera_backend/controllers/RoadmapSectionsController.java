package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.RoadmapTopicsService;
import com.navera.navera_backend.abstracts.UserProgressService;
import com.navera.navera_backend.otds.ProgressResponse;
import com.navera.navera_backend.otds.RoadmapTopicsResponse;
import com.navera.navera_backend.shared.GlobaleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/roadmap-sections")
public class RoadmapSectionsController {
    @Autowired
    private RoadmapTopicsService roadmapTopicsService;


    @Autowired
    private UserProgressService userProgressService;

    @GetMapping("/{roadmapSectionId}/roadmap-topics")
    public ResponseEntity<GlobaleResponse<List<RoadmapTopicsResponse>>> findAllByRoadmapSection(@PathVariable Long roadmapSectionId) {
        List<RoadmapTopicsResponse> RoadmapTopics = roadmapTopicsService.findAllByRoadmapSection(roadmapSectionId);
        return new ResponseEntity<>(new GlobaleResponse<>(RoadmapTopics), HttpStatus.OK);
    }

    @GetMapping("/{roadmapSectionId}/progress")
    public ResponseEntity<GlobaleResponse<ProgressResponse>> getProgressForOneSection(@PathVariable Long roadmapSectionId) {
        ProgressResponse response = userProgressService.getProgressForOneSection(roadmapSectionId);
        return new ResponseEntity<>(new GlobaleResponse<>(response), HttpStatus.OK);
    }
}
