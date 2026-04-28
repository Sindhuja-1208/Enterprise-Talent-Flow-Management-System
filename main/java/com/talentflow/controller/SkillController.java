package com.talentflow.controller;


import com.talentflow.dto.SkillRequestDTO;
import com.talentflow.dto.SkillResponseDTO;
import com.talentflow.entity.Skill;
import com.talentflow.service.SkillService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Skills")
public class SkillController {
    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;

    }

    //user add skill

@PreAuthorize("hasRole('CANDIDATE')")
@PostMapping
    public SkillResponseDTO addSkill(Authentication authentication, @RequestBody SkillRequestDTO dto){
        String email=authentication.getName();
        return skillService.addSkill(email,dto);
    }


    //user view own skills

    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping("/my")
    public List<SkillResponseDTO> mySkills(Authentication authentication){
        String email= authentication.getName();
        return skillService.getMySkills(email);
    }


    //ADMIN VIEW ALL SKILLS

    @PreAuthorize("hasRole('ADMIN')  or hasRole('RECRUITER')")
    @GetMapping("/all")
    public List<Skill> allSkills(){
        return skillService.getAllSkills();
    }
    // USER DELETE OWN SKILL

    @PreAuthorize("hasRole('CANDIDATE')")
    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable Long id, Authentication authentication){

        String email = authentication.getName();
        skillService.deleteSkill(id, email);

        return "Skill deleted successfully";
    }

@PreAuthorize("hasRole('CANDIDATE')")
@PutMapping("/{id}")
    public SkillResponseDTO updateSkill(Authentication authentication,@PathVariable Long id,@RequestBody SkillRequestDTO dto){
        String email=authentication.getName();
        return skillService.updateSkill(email,id,dto);

    }


















}
