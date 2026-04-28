package com.talentflow.controller;


import com.talentflow.dto.JobRequestDTO;
import com.talentflow.entity.Job;
import com.talentflow.service.JobService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {
    private final JobService jobService;
    public JobController(JobService jobService){
        this.jobService=jobService;

    }

    @PreAuthorize("hasRole('PROJECT_MANAGER') or hasRole('ADMIN')")
    @PostMapping
    public Job createJob(Authentication authentication, @RequestBody JobRequestDTO dto){
        String adminEmail=authentication.getName();
        return jobService.createJob(adminEmail,dto);


    }
    @GetMapping
    public List<Job> getJobs(){
        return jobService.getAllJobs();
    }

    //ADMIN DELETE JOB

    @PreAuthorize("hasRole('PROJECT_MANAGER') or hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id){
        jobService.deleteJob(id);
        return "Job deleted succesfully";
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id){
        return jobService.getJobById(id);
    }


@PreAuthorize("hasRole('PROJECT_MANAGER') or hasRole('ADMIN')")
@PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id,@RequestBody JobRequestDTO dto){
        return jobService.updateJob(id,dto);

    }
}
