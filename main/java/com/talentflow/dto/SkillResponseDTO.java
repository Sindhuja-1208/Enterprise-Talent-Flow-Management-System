package com.talentflow.dto;
public class SkillResponseDTO {

    private Long id;          // ADD THIS
    private String skillName;
    private int experience;

    public SkillResponseDTO(Long id, String skillName, int experience) {
        this.id = id;
        this.skillName = skillName;
        this.experience = experience;
    }

    public Long getId() {
        return id;
    }

    public String getSkillName() {
        return skillName;
    }

    public int getExperience() {
        return experience;
    }
}

