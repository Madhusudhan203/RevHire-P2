package com.revhire.service;

import com.revhire.exception.DuplicateApplicationException;
import com.revhire.model.*;
import com.revhire.repository.ApplicationRepository;
import com.revhire.repository.JobRepository;
import com.revhire.repository.NotificationRepository;
import com.revhire.repository.ResumeRepository;
import org.antlr.v4.runtime.misc.LogManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobSeekerService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private NotificationRepository notificationRepository;
    /**
     * Withdraws an application by updating its status.
     * Replaces manual SQL UPDATE in ApplicationDAO.
     */
    @Transactional
    public boolean withdrawApplication(int applicationId, int jobSeekerId, String reason) {
        return applicationRepository.findById(applicationId)
                .filter(app -> app.getJobSeekerId() == jobSeekerId)
                .map(app -> {
                    app.setStatus("WITHDRAWN");
                    app.setWithdrawnReason(reason);
                    applicationRepository.save(app);
                    return true;
                }).orElse(false);
    }

    /**
     * Views all applications for a specific job seeker.
     * Replaces getApplicationsByJobSeeker in ApplicationDAO.
     */
    @Transactional(readOnly = true)
    public List<Application> viewMyApplications(int jobSeekerId) {
        return applicationRepository.findByJobSeekerIdOrderByAppliedDateDesc(jobSeekerId);
    }

    public List<Job> searchJobs(String role, String location, Integer experience, String company) {
        // 1. If company is provided, prioritize company search
        if (company != null && !company.isBlank()) {
            return jobRepository.findJobsByCompanyName(company);
        }

        // 2. Normalize inputs to empty strings for 'Containing' queries if they are null
        String searchTitle = (role == null) ? "" : role;
        String searchLocation = (location == null) ? "" : location;

        // 3. Search with Experience Filter if provided
        if (experience != null && experience >= 0) {
            return jobRepository.findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndExperienceRequiredLessThanEqualAndStatus(
                    searchTitle, searchLocation, experience, "OPEN");
        }

        // 4. Default Search by Title and Location
        return jobRepository.findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndStatus(
                searchTitle, searchLocation, "OPEN");
    }

    /**
     * Applies for a job with duplicate check.
     * Replaces apply() logic in ApplicationDAO.
     */
    @Transactional
    public boolean applyJob(int jobId, int userId, String coverLetter) {

        if (applicationRepository.existsByJobIdAndJobSeekerId(jobId, userId)) {
            throw new DuplicateApplicationException(jobId);
        }

        // 1. Normal application logic
        Application application = new Application();
        application.setJobId(jobId);
        application.setJobSeekerId(userId);
        application.setCoverLetter(coverLetter);
        application.setStatus("APPLIED");
        applicationRepository.save(application);

        // 2. Fetch the job details to find the Employer ID
        // This must happen BEFORE the return statement
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // 3. Create the notification for the Employer
        Notification employerNote = new Notification();
        employerNote.setUserId(job.getEmployerId()); // Notify the job owner
        employerNote.setMessage("New application received for: " + job.getTitle());
        employerNote.setRead(false);
        notificationRepository.save(employerNote);

        // 4. Finally, return true
        return true;
    }
    /**
     * Saves or updates a resume using JPA's save() which handles both cases.
     * Replaces resumeExists check + create/update logic in ResumeDAO.
     */
    public boolean saveResume(Resume resume) {
        // JpaRepository.save() automatically performs an update if the ID (userId) exists
        resumeRepository.save(resume);
        return true;
    }
}