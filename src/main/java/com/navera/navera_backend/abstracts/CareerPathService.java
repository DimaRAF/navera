package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.entities.CareerPaths;
import com.navera.navera_backend.otds.CareerPathCreate;
import com.navera.navera_backend.otds.CareerPathUpdate;

import java.util.List;

public interface CareerPathService {
    CareerPaths findOne(Long career_path_id);

    List<CareerPaths> findAll();

    void deleteOneCareerPath(Long career_path_id);

    CareerPaths updateCareerPath(Long career_path_id, CareerPathUpdate Career_path);

    CareerPaths createOneCareerPath(CareerPathCreate Career_path);

}
