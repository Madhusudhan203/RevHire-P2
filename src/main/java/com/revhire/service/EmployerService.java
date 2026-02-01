package com.revhire.service;

import com.revhire.model.*;
import com.revhire.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployerService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private EmployerRepository employerRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    public boolean isCompanyRegistered(int employerId) {
        return employerRepository.existsByEmployerId(employerId);
    }

    public boolean registerCompany(
            int employerId, String name, String industry, int size,
            String description, String website, String location
    ) {
        Company company = new Company();
        company.setEmployerId(employerId);
        company.setCompanyName(name);
        company.setIndustry(industry);
        company.setCompanySize(size);
        company.setDescription(description);
        company.setWebsite(website);
        company.setLocation(location);
        employerRepository.save(company);
        return true;
    }

    public boolean postJob(
            int employerId, String title, String description, String requiredSkills,
            int experienceRequired, String educationRequired, String location,
            int minSalary, int maxSalary, String jobType, String deadline
    ) {
        Job job = new Job();
        job.setEmployerId(employerId);
        job.setTitle(title);
        job.setDescription(description);
        job.setRequiredSkills(requiredSkills);
        job.setExperienceRequired(experienceRequired);
        job.setEducationRequired(educationRequired);
        job.setLocation(location);
        job.setSalaryMin(minSalary);
        job.setSalaryMax(maxSalary);
        job.setJobType(jobType);
        job.setDeadline(LocalDate.parse(deadline));
        job.setStatus("OPEN");
        jobRepository.save(job);
        return true;
    }

    public List<Application> viewApplicants(int employerId) {
        return applicationRepository.findApplicationsByEmployerId(employerId);
    }

    @Transactional
    public boolean updateApplicationStatus(int applicationId, String status, String comment) {
        // 1. Execute the update and get the count of affected rows
        int rowsUpdated = applicationRepository.updateStatus(applicationId, status, comment);

        // 2. If at least one row was updated, proceed to notify
        if (rowsUpdated > 0) {
            // Find the application to get the job seeker's ID for the notification
            applicationRepository.findById(applicationId).ifPresent(app -> {
                Notification notification = new Notification();
                notification.setUserId(app.getJobSeekerId());
                notification.setMessage("Application Status Update: Your application for Job ID " +
                        app.getJobId() + " is now " + status + ".");
                notification.setRead(false);
                notificationRepository.save(notification);
            });
            return true; // This will stop the "Failed to update status" message
        }
        return false;
    }
}