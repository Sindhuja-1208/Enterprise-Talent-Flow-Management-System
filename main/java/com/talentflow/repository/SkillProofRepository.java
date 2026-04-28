package com.talentflow.repository;

import com.talentflow.entity.SkillProof;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SkillProofRepository extends JpaRepository<SkillProof, Long> {

    Page<SkillProof>  findByUserEmail(String email, Pageable pageable);
    @Query("SELECT sp FROM SkillProof sp WHERE " +
            "LOWER(sp.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(sp.skill.skillName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<SkillProof> searchProofs(String keyword, Pageable pageable);
}