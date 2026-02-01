package com.revhire.controller;

import com.revhire.model.*;
import com.revhire.service.JobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class JobSeekerController {

    @Autowired
    private JobSeekerService service;

    public List<Job> searchJobs(
            String role, String location, Integer experience, String company
    ) {
        // Validation logic remains, but data retrieval is handled by the Spring Service
        return service.searchJobs(role, location, experience, company);
    }

    public boolean applyJob(int jobId, int userId, String coverLetter) {
        if (jobId <= 0) {
            throw new IllegalArgumentException("Invalid Job ID");
        }
        return service.applyJob(jobId, userId, coverLetter);
    }

    public List<Application> viewApplications(int userId) {
        return service.viewMyApplications(userId);
    }

    public boolean withdrawApplication(int appId, int userId, String reason) {
        if (appId <= 0) {
            throw new IllegalArgumentException("Invalid Application ID");
        }
        return service.withdrawApplication(appId, userId, reason);
    }

    public boolean saveResume(Resume resume) {
        if (resume == null || resume.getUserId() <= 0) {
            throw new IllegalArgumentException("Invalid Resume data");
        }
        return service.saveResume(resume);
    }
}