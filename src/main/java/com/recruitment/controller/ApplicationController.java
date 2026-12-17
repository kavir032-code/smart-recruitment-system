package com.recruitment.controller;

import com.recruitment.model.Application;
import com.recruitment.model.Job;
import com.recruitment.model.User;
import com.recruitment.repository.ApplicationRepository;
import com.recruitment.repository.JobRepository;
import com.recruitment.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationRepository appRepo;
    private final JobRepository jobRepo;
    private final UserRepository userRepo;

    public ApplicationController(ApplicationRepository appRepo, JobRepository jobRepo, UserRepository userRepo) {
        this.appRepo = appRepo;
        this.jobRepo = jobRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/apply/{jobId}")
    public Application apply(@PathVariable Long jobId, @RequestBody Map<String, String> body, Authentication auth) {
        User candidate = userRepo.findByEmail(auth.getName()).orElseThrow();
        Job job = jobRepo.findById(jobId).orElseThrow();
        Application app = new Application();
        app.setJob(job);
        app.setCandidate(candidate);
        app.setResumeUrl(body.getOrDefault("resumeUrl", "N/A"));
        return appRepo.save(app);
    }

    @GetMapping("/my")
    public List<Application> myApplications(Authentication auth) {
        User candidate = userRepo.findByEmail(auth.getName()).orElseThrow();
        return appRepo.findByCandidateId(candidate.getId());
    }

    @GetMapping("/job/{jobId}")
    public List<Application> applicationsForJob(@PathVariable Long jobId) {
        return appRepo.findByJobId(jobId);
    }

    @PatchMapping("/{appId}/status")
    public Application updateStatus(@PathVariable Long appId, @RequestBody Map<String, String> body) {
        Application app = appRepo.findById(appId).orElseThrow();
        app.setStatus(body.get("status"));
        return appRepo.save(app);
    }
}
