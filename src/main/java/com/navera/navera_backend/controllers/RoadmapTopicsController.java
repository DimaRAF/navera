package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.ResourcesService;
import com.navera.navera_backend.abstracts.UserProgressService;
import com.navera.navera_backend.otds.ResourcesResponse;
import com.navera.navera_backend.shared.GlobaleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roadmap-topics")
public class RoadmapTopicsController {
    @Autowired
    private ResourcesService resourcesService;

    @Autowired
    private UserProgressService userProgressService;

    @GetMapping("/{roadmapTopicsId}/resources")
    public ResponseEntity<GlobaleResponse<List<ResourcesResponse>>> findAllByRoadmapTopics_RoadmapTopicId(@PathVariable Long roadmapTopicsId) {
        List<ResourcesResponse> resources = resourcesService.findAllByRoadmapTopics_RoadmapTopicId(roadmapTopicsId);
        return new ResponseEntity<>(new GlobaleResponse<>(resources), HttpStatus.OK);
    }

    @PatchMapping("/{topicId}/toggle")
    public ResponseEntity<GlobaleResponse<String>> completeOrUncompletedTopic(@PathVariable Long topicId) {
        userProgressService.toggleProgress(topicId);
        return ResponseEntity.ok(new GlobaleResponse<>("Progress updated successfully"));
    }


}
