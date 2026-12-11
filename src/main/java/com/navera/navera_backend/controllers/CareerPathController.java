package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.*;
import com.navera.navera_backend.entities.CareerPaths;
import com.navera.navera_backend.otds.*;
import com.navera.navera_backend.shared.GlobaleResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/career_paths")
public class CareerPathController {
    //DEPENDENCY INJECTION IT MAKE THE CONTROLLER TOOK TO NEXT LAYER SERVICE
    @Autowired
    private CareerPathService careerPathService;
    //the same of AutoWIRED
    // public career_path_controller(CareerPathService careerPathService) {
    //  this.careerPathService = careerPathService;
    // }

    @Autowired
    private SkillsService skillsService;

    @Autowired
    private CareerOpportunitiesService careerOpportunitiesService;

    @Autowired
    private RoadmapSectionsService roadmapSectionsService;


    @Autowired
    private UserProgressService userProgressService;


    @GetMapping
    public ResponseEntity<GlobaleResponse<List<CareerPaths>>> findAll() {
        List<CareerPaths> Career_paths = careerPathService.findAll();
        return new ResponseEntity<>(new GlobaleResponse<>(Career_paths), HttpStatus.OK);
    }

    //controller should take the request from client then validate forward it to the service then return the result to the client
    @GetMapping("/{career_path_id}")
    public ResponseEntity<GlobaleResponse<CareerPaths>> findOne(@PathVariable Long career_path_id) {
        CareerPaths Career_path = careerPathService.findOne(career_path_id);
        return new ResponseEntity<>(new GlobaleResponse<>(Career_path), HttpStatus.OK);
    }

    @PutMapping("/{career_path_id}")
    public ResponseEntity<GlobaleResponse<CareerPaths>> updateCareerPath(@PathVariable Long career_path_id,
                                                                         @RequestBody @Valid CareerPathUpdate Career_path_update) {
        CareerPaths existingCareer_path = careerPathService.updateCareerPath(career_path_id, Career_path_update);
        return new ResponseEntity<>(new GlobaleResponse<>(existingCareer_path), HttpStatus.OK);
    }

    @DeleteMapping("/{career_path_id}")
    public ResponseEntity<Void> deleteOneCareerPath(@PathVariable Long career_path_id) {
        careerPathService.deleteOneCareerPath(career_path_id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity<GlobaleResponse<CareerPaths>> createOneCareerPath(@RequestBody @Valid CareerPathCreate Career_path) {
        CareerPaths newCareerPath = careerPathService.createOneCareerPath(Career_path);
        return new ResponseEntity<>(new GlobaleResponse<>(newCareerPath), HttpStatus.CREATED);
    }


    @GetMapping("/{career_path_id}/skills")
    public ResponseEntity<GlobaleResponse<List<SkillsResponse>>> findAllSkillsByCareerPath(@PathVariable Long career_path_id) {
        List<SkillsResponse> skills = skillsService.findAllByCareerPath_CareerPathId(career_path_id);
        return new ResponseEntity<>(new GlobaleResponse<>(skills), HttpStatus.OK);
    }

    @GetMapping("/{career_path_id}/career-opportunities")
    public ResponseEntity<GlobaleResponse<List<CareerOpportunitiesResponse>>> findAllOpportunitiesByCareerPath(@PathVariable Long career_path_id) {
        List<CareerOpportunitiesResponse> careerOpportunities = careerOpportunitiesService.findAllByCareerPath_CareerPathId(career_path_id);
        return new ResponseEntity<>(new GlobaleResponse<>(careerOpportunities), HttpStatus.OK);
    }

    @GetMapping("/{career_path_id}/roadmap-sections")
    public ResponseEntity<GlobaleResponse<List<RoadmapSectionsResponse>>> findAllRoadmapSectionsByCareerPath(@PathVariable Long career_path_id) {
        List<RoadmapSectionsResponse> roadmapSections = roadmapSectionsService.findAllByCareerPath_CareerPathId(career_path_id);
        return new ResponseEntity<>(new GlobaleResponse<>(roadmapSections), HttpStatus.OK);
    }

    @GetMapping("/{career_path_id}/progress")
    public ResponseEntity<GlobaleResponse<ProgressResponse>> getProgressForOneCareerPath(@PathVariable Long career_path_id) {
        ProgressResponse response = userProgressService.getProgressForOneCareerPath(career_path_id);
        return new ResponseEntity<>(new GlobaleResponse<>(response), HttpStatus.OK);
    }


}

