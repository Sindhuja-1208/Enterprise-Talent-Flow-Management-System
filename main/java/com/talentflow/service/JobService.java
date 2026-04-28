package com.talentflow.service;


import com.talentflow.dto.JobRequestDTO;
import com.talentflow.entity.Job;
import com.talentflow.repository.ApplicationRepository;
import com.talentflow.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    public JobService(JobRepository jobRepository,ApplicationRepository applicationRepository){
        this.jobRepository=jobRepository;
        this.applicationRepository=applicationRepository;
    }

    //ADMIN CREATE JOB
    public Job createJob(String adminEmail, JobRequestDTO dto){
        Job job=new Job();
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setCompany(dto.getCompany());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        job.setCreatedAt(LocalDateTime.now());
        job.setCreatedBy(adminEmail);
        return jobRepository.save(job);


    }

    //VIEW ALL JOBS

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    //DELETE JOB
    @Transactional
    public void deleteJob(Long id){
        applicationRepository.deleteByJobId(id);
        jobRepository.deleteById(id);
    }


    // GET JOB BY ID
    public Job getJobById(Long id){
        return jobRepository.findById(id).orElseThrow(()-> new RuntimeException("job not found"));
    }


    //Update the job by id

    public Job updateJob(Long id,JobRequestDTO dto){
        Job job=jobRepository.findById(id).orElseThrow(()-> new RuntimeException("job not found"));
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        job.setCompany(dto.getCompany());
        return jobRepository.save(job);
    }
}
