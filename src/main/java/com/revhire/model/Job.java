package com.revhire.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import org.hibernate.annotations.CreationTimestamp;

/**
 * Entity class representing a Job posting.
 * Mapped to the 'jobs' table in the RevHire database.
 */
@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private int id;

    @Column(name = "employer_id", nullable = false)
    private int employerId;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "required_skills", columnDefinition = "TEXT")
    private String requiredSkills;

    @Column(name = "experience_required")
    private int experienceRequired;

    @Column(name = "education_required")
    private String educationRequired;

    @Column(nullable = false)
    private String location;

    @Column(name = "salary_min")
    private int salaryMin;

    @Column(name = "salary_max")
    private int salaryMax;

    @Column(name = "job_type")
    private String jobType;

    @Column(nullable = false)
    private String status = "OPEN";

    private LocalDate deadline;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private java.sql.Timestamp createdAt;

    /**
     * Custom constructor to match your existing UI logic for search results.
     */
    public Job(int id, String title, String location, int salaryMin, int salaryMax, String jobType) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.jobType = jobType;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + location + " | ₹" +
                salaryMin + " - " + salaryMax + " | " + jobType;
    }
}