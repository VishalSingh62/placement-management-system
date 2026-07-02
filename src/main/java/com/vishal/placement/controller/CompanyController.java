package com.vishal.placement.controller;

import com.vishal.placement.entity.Company;
import com.vishal.placement.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    // Example: http://localhost:8080/companies/add?name=Microsoft&industry=IT&location=Hyderabad
    @GetMapping("/add")
    public String addCompany(
            @RequestParam(defaultValue = "Google") String name,
            @RequestParam(defaultValue = "Information Technology") String industry,
            @RequestParam(defaultValue = "Bangalore") String location) {

        Company company = new Company();
        company.setCompanyName(name);
        company.setIndustry(industry);
        company.setLocation(location);
        company.setWebsite("www." + name.toLowerCase().replaceAll(" ", "") + ".com");

        companyService.saveCompany(company);
        return "Company " + name + " Saved Successfully!";
    }

    @GetMapping("/all")
    public List<Company> getAllCompanies() {
        return companyService.getAllCompanies();
    }
}