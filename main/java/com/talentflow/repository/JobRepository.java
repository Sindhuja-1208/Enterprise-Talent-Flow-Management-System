package com.talentflow.repository;

import com.talentflow.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public  interface  JobRepository extends JpaRepository<Job,Long> {
}
