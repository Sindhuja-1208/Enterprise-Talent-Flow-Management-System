package com.talentflow.service;

import com.talentflow.dto.SkillRequestDTO;
import com.talentflow.dto.SkillResponseDTO;
import com.talentflow.entity.Skill;
import com.talentflow.entity.User;
import com.talentflow.exception.ResourceNotFoundException;
import com.talentflow.repository.SkillRepository;
import com.talentflow.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class SkillService {

    private final SkillRepository skillRepository;
    private final UserRepository userRepository;

    public SkillService(SkillRepository skillRepository, UserRepository userRepository) {
        this.skillRepository = skillRepository;
        this.userRepository = userRepository;
    }

    //user adds skills
    public SkillResponseDTO addSkill(String email, SkillRequestDTO dto) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        Skill skill = new Skill();
        skill.setSkillName(dto.getSkillName());
        skill.setExperience(dto.getExperience());
        skill.setUser(user);



        Skill saved = skillRepository.save(skill);
        return new SkillResponseDTO(
                saved.getId(),        // ADD THIS
                saved.getSkillName(),
                saved.getExperience()
        );



    }


    public List<SkillResponseDTO> getMySkills(String email){

        List<Skill> skills=skillRepository.findByUserEmail(email);

        return skills.stream()
                .map(s -> new SkillResponseDTO(
                        s.getId(),            // ADD THIS
                        s.getSkillName(),
                        s.getExperience()
                ))

                .collect(Collectors.toList());
    }


    //ADMIN VIEW ALL SKILLS
    public List<Skill> getAllSkills(){
        return skillRepository.findAll();
    }

    public void deleteSkill(Long id, String email){

        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found"));

        // check skill belongs to logged-in user
        if(!skill.getUser().getEmail().equals(email)){
            throw new RuntimeException("You are not allowed to delete this skill");
        }

        skillRepository.delete(skill);
    }

    //user update skill
    public SkillResponseDTO updateSkill(String email,Long skillId,SkillRequestDTO dto){
        Skill skill=skillRepository.findById(skillId).orElseThrow(()-> new RuntimeException("skill not found"));
        if(!skill.getUser().getEmail().equals(email)){
            throw new RuntimeException("you cannot update the skill");

        }
        skill.setSkillName(dto.getSkillName());
        skill.setExperience(dto.getExperience());

        Skill updated =skillRepository.save(skill);
        return new SkillResponseDTO(updated.getId(), updated.getSkillName(), updated.getExperience());
    }











}
