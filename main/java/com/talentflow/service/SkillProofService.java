package com.talentflow.service;

import com.talentflow.dto.SkillProofDTO;
import com.talentflow.dto.SkillProofResponseDTO;
import org.springframework.data.domain.Page;

public interface SkillProofService {

    SkillProofResponseDTO addProof(String email, SkillProofDTO dto);

    Page<SkillProofResponseDTO> getMyProofs(String email, int page, int size);

    Page<SkillProofResponseDTO> getAllProofs(int page, int size);

    void deleteProof(String email, Long proofId);

    SkillProofResponseDTO updateProof(String email, Long proofId, SkillProofDTO dto);

    // ✅ FIXED METHOD SIGNATURE
    Page<SkillProofResponseDTO> searchProofs(
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    );
}