package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.CareerOpportunitiesResponse;

import java.util.List;

public interface CareerOpportunitiesService {
    List<CareerOpportunitiesResponse> findAllByCareerPath_CareerPathId(Long CareerPathId);
}
