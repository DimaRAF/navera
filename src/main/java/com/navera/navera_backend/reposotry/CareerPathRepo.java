package com.navera.navera_backend.reposotry;

import com.navera.navera_backend.entities.CareerPaths;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareerPathRepo extends JpaRepository<CareerPaths, Long> {

}
