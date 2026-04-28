package com.talentflow.repository;

import com.talentflow.entity.Application;
import com.talentflow.entity.Job;
import com.talentflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository  extends JpaRepository<Application,Long> {

    List<Application> findByUserEmail(String email);
    List<Application>  findByJobId(Long jobId);
    Optional<Application> findByUserAndJob(User user, Job job);
    @Transactional
    void deleteByJobId(Long jobId);

}
