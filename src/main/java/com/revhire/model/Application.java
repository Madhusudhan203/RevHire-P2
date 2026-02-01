package com.revhire.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.sql.Timestamp;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private int applicationId;

    @Column(name = "job_id", nullable = false)
    private int jobId;

    @Column(name = "job_seeker_id", nullable = false)
    private int jobSeekerId;

    @Column(nullable = false)
    private String status = "APPLIED";

    @Column(name = "cover_letter", columnDefinition = "TEXT")
    private String coverLetter;

    @Column(name = "withdrawn_reason")
    private String withdrawnReason;

    // NEW FIELD ADDED HERE
    @Column(name = "feedback", columnDefinition = "TEXT")
    private String feedback;

    @CreationTimestamp
    @Column(name = "applied_date", updatable = false)
    private Timestamp appliedDate;

    @Transient
    private String jobTitle;

    @Transient
    private String companyName;

    @Override
    public String toString() {
        if (jobTitle != null && companyName != null) {
            return applicationId + " | " + jobTitle + " | " + companyName + " | " + status + " | " + appliedDate + (feedback != null ? " | Feedback: " + feedback : "");
        }
        return applicationId + " | Job ID: " + jobId + " | Applicant ID: " + jobSeekerId + " | Status: " + status + " | Applied On: " + appliedDate;
    }
}