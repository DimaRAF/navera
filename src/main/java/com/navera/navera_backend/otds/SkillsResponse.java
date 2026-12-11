package com.navera.navera_backend.otds;

public record SkillsResponse(
        Long skillId,
        String skillName,
        String level,
        Integer progressOrder) {
}
