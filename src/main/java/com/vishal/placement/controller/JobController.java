package com.vishal.placement.controller;

import com.vishal.placement.entity.Job;
import com.vishal.placement.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Example: http://localhost:8080/jobs/add?title=Data Analyst&company=TCS&package=7.5&branch=All
    @GetMapping("/add")
    public String addJob(
            @RequestParam(defaultValue = "Software Engineer Intern") String title,
            @RequestParam(defaultValue = "Google") String company,
            @RequestParam(defaultValue = "15.5") Double lpaPackage,
            @RequestParam(defaultValue = "CSE") String branch) {

        Job job = new Job();
        job.setJobTitle(title);
        job.setCompanyName(company);
        job.setLpaPackage(lpaPackage);
        job.setEligibleBranch(branch);
        job.setDescription("Role requires strong fundamentals and problem solving.");

        jobService.saveJob(job);
        return "Job for " + title + " Posted Successfully!";
    }

    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }
}