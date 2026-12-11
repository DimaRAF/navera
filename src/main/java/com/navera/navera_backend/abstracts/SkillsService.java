package com.navera.navera_backend.abstracts;


import com.navera.navera_backend.otds.SkillsResponse;

import java.util.List;

public interface SkillsService {
    List<SkillsResponse> findAllByCareerPath_CareerPathId(Long CareerPathId);

}
