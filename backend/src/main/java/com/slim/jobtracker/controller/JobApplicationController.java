package com.slim.jobtracker.controller;


import com.slim.jobtracker.model.JobApplication;
import com.slim.jobtracker.repository.JobApplicationRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationRepository jobApplicationRepository;
    public JobApplicationController(JobApplicationRepository jobApplicationRepository){
        this.jobApplicationRepository = jobApplicationRepository;
    }
    @GetMapping
    public List<JobApplication> getAll(){
        return jobApplicationRepository.findAll();
    }
    @PostMapping
    public JobApplication create(@Valid @RequestBody JobApplication jobApplication){
        return jobApplicationRepository.save(jobApplication);
    }

}
