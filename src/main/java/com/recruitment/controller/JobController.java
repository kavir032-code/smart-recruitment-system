package com.recruitment.controller;

import com.recruitment.model.Job;
import com.recruitment.model.User;
import com.recruitment.repository.JobRepository;
import com.recruitment.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobRepository jobRepo;
    private final UserRepository userRepo;

    public JobController(JobRepository jobRepo, UserRepository userRepo) {
        this.jobRepo = jobRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    @PostMapping
    public Job createJob(@RequestBody Job job, Authentication auth) {
        User recruiter = userRepo.findByEmail(auth.getName()).orElseThrow();
        job.setRecruiter(recruiter);
        return jobRepo.save(job);
    }
}
