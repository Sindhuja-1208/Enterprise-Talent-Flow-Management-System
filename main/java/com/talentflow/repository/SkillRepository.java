package com.talentflow.repository;

import com.talentflow.entity.Skill;
import com.talentflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill,Long> {
    List<Skill> findByUserEmail(String email);
    void deleteByUser(User user);


}
