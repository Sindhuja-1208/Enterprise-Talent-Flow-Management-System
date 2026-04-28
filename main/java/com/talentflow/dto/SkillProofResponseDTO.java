package com.talentflow.dto;

import java.time.LocalDateTime;

public class SkillProofResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String proofLink;
    private String experienceLevel;
    private String skillName;
    private String userEmail;
    private LocalDateTime createdAt;

    public SkillProofResponseDTO(Long id,
                                 String title,
                                 String description,
                                 String proofLink,
                                 String experienceLevel,
                                 String skillName,
                                 String userEmail,
                                 LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.proofLink = proofLink;
        this.experienceLevel = experienceLevel;
        this.skillName = skillName;
        this.userEmail = userEmail;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getProofLink() { return proofLink; }
    public String getExperienceLevel() { return experienceLevel; }
    public String getSkillName() { return skillName; }
    public String getUserEmail() { return userEmail; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}