package com.vishal.placement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobTitle;      // e.g., Software Engineer, Data Analyst
    private String companyName;   // Direct mapping for easy frontend handling
    private Double lpaPackage;    // e.g., 12.5 (LPA)
    private String eligibleBranch;// e.g., CSE, ECE
    private String description;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public Double getLpaPackage() { return lpaPackage; }
    public void setLpaPackage(Double lpaPackage) { this.lpaPackage = lpaPackage; }

    public String getEligibleBranch() { return eligibleBranch; }
    public void setEligibleBranch(String eligibleBranch) { this.eligibleBranch = eligibleBranch; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}