package com.navera.navera_backend.services;


import com.navera.navera_backend.abstracts.CareerOpportunitiesService;
import com.navera.navera_backend.otds.CareerOpportunitiesResponse;
import com.navera.navera_backend.reposotry.CareerOpportunitiesRepo;
import com.navera.navera_backend.reposotry.CareerPathRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareerOpportunitiesServiceImpl implements CareerOpportunitiesService {
    @Autowired
    private CareerOpportunitiesRepo careerOpportunitiesRepo;
    @Autowired
    private CareerPathRepo careerPathRepo;

    @Override
    public List<CareerOpportunitiesResponse> findAllByCareerPath_CareerPathId(Long CareerPathId) {
        careerPathRepo.findById(CareerPathId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Career path with this id " + CareerPathId + " not found"));

        List<CareerOpportunitiesResponse> careerOpportunitiesResponse = careerOpportunitiesRepo.findAllByCareerPath_CareerPathId(CareerPathId).stream()
                .map(careerOpportunitie -> new CareerOpportunitiesResponse(
                        careerOpportunitie.getCareerOpportunitieId(),
                        careerOpportunitie.getTitle()
                ))
                .toList();

        return careerOpportunitiesResponse;
    }
}
