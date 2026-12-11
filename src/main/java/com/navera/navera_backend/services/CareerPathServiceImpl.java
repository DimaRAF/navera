package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.CareerPathService;
import com.navera.navera_backend.entities.CareerPaths;
import com.navera.navera_backend.otds.CareerPathCreate;
import com.navera.navera_backend.otds.CareerPathUpdate;
import com.navera.navera_backend.reposotry.CareerPathRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import com.navera.navera_backend.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CareerPathServiceImpl implements CareerPathService {


    @Autowired
    private CareerPathRepo CareerPathRepo;

    @Autowired
    private SecurityUtils securityUtils;


    @Override
    public CareerPaths findOne(Long career_path_id) {
        CareerPaths Career_path = CareerPathRepo.findById(career_path_id).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("Career path with this id " + career_path_id + " not found"));

        return Career_path;
    }

    @Override
    public List<CareerPaths> findAll() {
        return CareerPathRepo.findAll();
    }

    @Override
    public void deleteOneCareerPath(Long career_path_id) {
        Optional<CareerPaths> Career_path = CareerPathRepo.findById(career_path_id);
        Career_path.ifPresent(careerPaths -> CareerPathRepo.deleteById(career_path_id));
    }

    @Override
    public CareerPaths updateCareerPath(Long career_path_id, CareerPathUpdate Career_path) {
        CareerPaths existingCareer_path = CareerPathRepo.findById(career_path_id)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound(
                        "career path with this id " + career_path_id + " not found"
                ));


        existingCareer_path.setCareerName(Career_path.career_name());
        existingCareer_path.setAvgSalary(Career_path.avg_salary());
        existingCareer_path.setJobGrowth(Career_path.job_growth());
        existingCareer_path.setFeatured(Career_path.is_featured());
        CareerPathRepo.save(existingCareer_path);
        return existingCareer_path;
    }

    @Override
    public CareerPaths createOneCareerPath(CareerPathCreate Career_pathCreate) {
        CareerPaths career_path = new CareerPaths();

        career_path.setCareerName(Career_pathCreate.career_name());
        career_path.setFeatured(Career_pathCreate.is_featured());
        career_path.setIcon(Career_pathCreate.icon());
        career_path.setJobGrowth(Career_pathCreate.job_growth());
        career_path.setOverview(Career_pathCreate.overview());
        career_path.setMarketDemand(Career_pathCreate.market_demand());
        career_path.setLearningDuration(Career_pathCreate.learning_duration());
        career_path.setDifficulty(Career_pathCreate.difficulty());
        career_path.setAvgSalary(Career_pathCreate.avg_salary());
        career_path.setDescription(Career_pathCreate.description());
        career_path.setGrowthRate(Career_pathCreate.growth_rate());


        //Career_paths.add(career_path); the same
        CareerPathRepo.save(career_path);
        return career_path;
    }
}
