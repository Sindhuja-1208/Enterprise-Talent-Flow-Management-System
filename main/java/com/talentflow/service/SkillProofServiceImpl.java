package com.talentflow.service;

import com.talentflow.dto.SkillProofDTO;
import com.talentflow.dto.SkillProofResponseDTO;
import com.talentflow.entity.Skill;
import com.talentflow.entity.SkillProof;
import com.talentflow.entity.User;
import com.talentflow.exception.ResourceNotFoundException;
import com.talentflow.repository.SkillProofRepository;
import com.talentflow.repository.SkillRepository;
import com.talentflow.repository.UserRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class SkillProofServiceImpl implements SkillProofService {

    private final SkillProofRepository proofRepository;
    private final SkillRepository skillRepository;
    private final UserRepository userRepository;

    public SkillProofServiceImpl(SkillProofRepository proofRepository,
                                 SkillRepository skillRepository,
                                 UserRepository userRepository) {
        this.proofRepository = proofRepository;
        this.skillRepository = skillRepository;
        this.userRepository = userRepository;
    }

    // ✅ ADD PROOF
    @Override
    public SkillProofResponseDTO addProof(String email, SkillProofDTO dto) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found"));

        if (!skill.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot add proof to another user's skill");
        }

        SkillProof proof = new SkillProof();
        proof.setTitle(dto.getTitle());
        proof.setDescription(dto.getDescription());
        proof.setProofLink(dto.getProofLink());
        proof.setExperienceLevel(dto.getExperienceLevel());
        proof.setSkill(skill);
        proof.setUser(user);

        SkillProof saved = proofRepository.save(proof);

        return mapToDTO(saved);
    }

    // ✅ MY PROOFS (PAGINATION)
    @Override
    public Page<SkillProofResponseDTO> getMyProofs(String email, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<SkillProof> proofPage = proofRepository.findByUserEmail(email, pageable);

        return proofPage.map(this::mapToDTO);
    }

    // ✅ ALL PROOFS (PAGINATION)
    @Override
    public Page<SkillProofResponseDTO> getAllProofs(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<SkillProof> proofPage = proofRepository.findAll(pageable);

        return proofPage.map(this::mapToDTO);
    }

    // ✅ DELETE
    @Override
    public void deleteProof(String email, Long proofId) {

        SkillProof proof = proofRepository.findById(proofId)
                .orElseThrow(() -> new ResourceNotFoundException("Proof not found"));

        if (!proof.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Unauthorized deletion attempt");
        }

        proofRepository.delete(proof);
    }

    // ✅ UPDATE
    @Override
    public SkillProofResponseDTO updateProof(String email, Long proofId, SkillProofDTO dto) {

        SkillProof proof = proofRepository.findById(proofId)
                .orElseThrow(() -> new ResourceNotFoundException("Proof not found"));

        User loggedInUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        boolean isAdmin = loggedInUser.getRole().getRoleName().equals("ADMIN");
        boolean isRecruiter=loggedInUser.getRole().getRoleName().equals("RECRUITER");

        boolean isOwner = proof.getUser().getEmail().equals(email);

        if (!isAdmin && !isRecruiter && !isOwner) {
            throw new RuntimeException("Unauthorized update attempt");
        }

        proof.setTitle(dto.getTitle());
        proof.setDescription(dto.getDescription());
        proof.setProofLink(dto.getProofLink());
        proof.setExperienceLevel(dto.getExperienceLevel());

        SkillProof updated = proofRepository.save(proof);

        return mapToDTO(updated);
    }

    // ✅ SEARCH + PAGINATION + SORTING
    @Override
    public Page<SkillProofResponseDTO> searchProofs(String keyword,
                                                    int page,
                                                    int size,
                                                    String sortBy,
                                                    String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<SkillProof> proofPage =
                proofRepository.searchProofs(keyword, pageable);

        return proofPage.map(this::mapToDTO);
    }

    // ✅ ENTITY → DTO MAPPING
    private SkillProofResponseDTO mapToDTO(SkillProof proof) {
        return new SkillProofResponseDTO(
                proof.getId(),
                proof.getTitle(),
                proof.getDescription(),
                proof.getProofLink(),
                proof.getExperienceLevel(),
                proof.getSkill().getSkillName(),
                proof.getUser().getEmail(),
                proof.getCreatedAt()
        );
    }
}