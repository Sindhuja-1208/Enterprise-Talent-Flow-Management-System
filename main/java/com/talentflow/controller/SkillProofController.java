package com.talentflow.controller;

import com.talentflow.dto.SkillProofDTO;
import com.talentflow.dto.SkillProofResponseDTO;
import com.talentflow.service.SkillProofService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/proofs")
public class SkillProofController {

    private final SkillProofService proofService;

    public SkillProofController(SkillProofService proofService) {
        this.proofService = proofService;
    }
    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping
    public ResponseEntity<SkillProofResponseDTO> addProof(
            @RequestBody SkillProofDTO dto,
            Authentication authentication) {

        String email = authentication.getName();
        return ResponseEntity.ok(proofService.addProof(email, dto));
    }
    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping("/my")
    public Page<SkillProofResponseDTO> getMyProofs(Authentication authentication,@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size){
        return proofService.getMyProofs(authentication.getName(),page,size);
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProof(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        proofService.deleteProof(email, id);
        return ResponseEntity.ok("Proof deleted successfully");
    }

    @PreAuthorize("hasRole('RECRUITER')or hasRole('ADMIN')")
    @GetMapping("/all")
    public Page<SkillProofResponseDTO> getAllProofs(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue = "5") int size){
        return proofService.getAllProofs(page, size);
    }

@PutMapping("/{id}")
@PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<SkillProofResponseDTO> updateProof(
            @PathVariable Long id,
            @RequestBody SkillProofDTO dto,
            Authentication authentication
    ){
        String email=authentication.getName();
        SkillProofResponseDTO response=proofService.updateProof(email,id,dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('RECRUITER')or hasRole('ADMIN')")
    public Page<SkillProofResponseDTO> searchProofs(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc")String direction
    ){
        return proofService.searchProofs(keyword, page, size, sortBy, direction);
    }

@PreAuthorize("hasRole('CANDIDATE')")
@PostMapping("/upload")
public String uploadProof(@RequestParam("file") MultipartFile file) throws Exception {

    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

    Path uploadPath = Paths.get("uploads");

    // create folder if not exists
    if (!Files.exists(uploadPath)) {
        Files.createDirectories(uploadPath);
    }

    Path filePath = uploadPath.resolve(fileName);
    Files.copy(file.getInputStream(), filePath);

    // 🔥 RETURN FULL URL
    return "http://localhost:8080/uploads/" + fileName;
}

}