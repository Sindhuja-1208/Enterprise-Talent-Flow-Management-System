package com.talentflow.controller;


import com.talentflow.entity.Application;
import com.talentflow.service.ApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService){
        this.applicationService=applicationService;
    }


    //CANDIDATE APPLY JOB
    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping("/{jobId}")
    public Application applyJob(Authentication authentication, @PathVariable Long jobId){
        String email=authentication.getName();
        return applicationService.applyJob(email,jobId);
    }


    //User view oun application
    @PreAuthorize(("hasRole('CANDIDATE')"))
    @GetMapping("/my")
    public List<Application> myApplications(Authentication authentication){
        String email=authentication.getName();
        return applicationService.myAppliactaions(email);
    }

    //admin view all applicants

    @PreAuthorize("hasRole('ADMIN') or hasRole('RECRUITER')")
    @GetMapping("/job/{jobId}")
    public List<Application> jobApplications(@PathVariable Long jobId){
        return applicationService.jobApplicants(jobId);
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('RECRUITER')")
    @GetMapping("/all")
    public List<Application> allApplications(){
        return applicationService.getAllApplications();

    }





    //ADMIN UPDATE STATUS

    @PreAuthorize("hasRole('ADMIN') or hasRole('RECRUITER')")
    @PutMapping("/{id}/status")
    public Application updateStatus(@PathVariable Long id,@RequestParam String status){
        return applicationService.updateStatus(id,status);
    }







}
