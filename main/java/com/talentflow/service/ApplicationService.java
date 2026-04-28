package com.talentflow.service;

import com.talentflow.entity.Application;
import com.talentflow.entity.Job;
import com.talentflow.entity.User;
import com.talentflow.repository.ApplicationRepository;
import com.talentflow.repository.JobRepository;
import com.talentflow.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public ApplicationService(ApplicationRepository applicationRepository,JobRepository jobRepository,UserRepository userRepository){
        this.applicationRepository=applicationRepository;
        this.jobRepository=jobRepository;
        this.userRepository=userRepository;
    }

    public Application applyJob(String email, Long jobId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // ✅ CHECK DUPLICATE
        Optional<Application> existing =
                applicationRepository.findByUserAndJob(user, job);

        if (existing.isPresent()) {
            throw new RuntimeException("Already applied for this job");
        }

        Application application = new Application();
        application.setUser(user);
        application.setJob(job);
        application.setStatus("APPLIED");
        application.setAppliedAt(LocalDateTime.now());

        return applicationRepository.save(application);
    }

    //candidate see own applications

    public List<Application> myAppliactaions(String email){
        return applicationRepository.findByUserEmail(email);
    }

    //ADMIN SEE APPLICANTS

    public List<Application> jobApplicants(Long jobId){
        return applicationRepository.findByJobId(jobId);
    }

    //ADMIN UPDATE STATUS
    public Application updateStatus(Long id,String status){
        Application app=applicationRepository.findById(id).orElseThrow(()-> new RuntimeException("Application not found"));
        app.setStatus(status);
        return applicationRepository.save(app);
    }

    public List<Application> getAllApplications(){
        return applicationRepository.findAll();
    }


}

