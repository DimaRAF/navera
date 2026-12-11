package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.SkillsService;
import com.navera.navera_backend.otds.SkillsResponse;
import com.navera.navera_backend.reposotry.CareerPathRepo;
import com.navera.navera_backend.reposotry.SkillsRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillsServiceImpl implements SkillsService {
    @Autowired
    private SkillsRepo skillsRepo;
    @Autowired
    private CareerPathRepo careerPathRepo;


    @Override
    public List<SkillsResponse> findAllByCareerPath_CareerPathId(Long CareerPathId) {
        careerPathRepo.findById(CareerPathId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Career path with this id " + CareerPathId + " not found"));

        List<SkillsResponse> skillResponse = skillsRepo.findAllByCareerPath_CareerPathId(CareerPathId).stream()
                .map(skill -> new SkillsResponse(
                        skill.getSkillId(),
                        skill.getSkillName(),
                        skill.getLevel(),
                        skill.getProgressOrder()
                ))
                .toList();
        ;

        return skillResponse;
    }
}
