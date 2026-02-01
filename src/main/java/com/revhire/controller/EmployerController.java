package com.revhire.controller;

import com.revhire.model.Application;
import com.revhire.service.EmployerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EmployerController {

    @Autowired
    private EmployerService service;

    public boolean isCompanyRegistered(int employerId) {
        return service.isCompanyRegistered(employerId);
    }

    public boolean registerCompany(
            int employerId, String name, String industry, int size,
            String description, String website, String location
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Company name required");
        }
        return service.registerCompany(
                employerId, name, industry, size,
                description, website, location
        );
    }

    public boolean postJob(
            int employerId, String title, String description, String skills,
            int experience, String education, String location,
            int minSalary, int maxSalary, String jobType, String deadline
    ) {
        if (minSalary > maxSalary) {
            throw new IllegalArgumentException("Invalid salary range");
        }
        return service.postJob(
                employerId, title, description, skills,
                experience, education, location,
                minSalary, maxSalary, jobType, deadline
        );
    }

    public List<Application> viewApplicants(int employerId) {
        return service.viewApplicants(employerId);
    }

    public boolean updateApplicationStatus(int appId, String status, String comment) {
        return service.updateApplicationStatus(appId, status, comment);
    }
}