package com.revhire.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;
import java.sql.Timestamp;

/**
 * Entity class representing a Job Seeker's Resume.
 * Mapped to the 'resume' table in the RevHire database.
 */
@Entity
@Table(name = "resume")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resume {

    @Id
    @Column(name = "user_id")
    private int userId;

    @Column(columnDefinition = "TEXT")
    private String objective;

    @Column(columnDefinition = "TEXT")
    private String education;

    @Column(columnDefinition = "TEXT")
    private String experience;

    @Column(columnDefinition = "TEXT")
    private String skills;

    @Column(columnDefinition = "TEXT")
    private String projects;

    /**
     * @UpdateTimestamp automatically updates this field whenever the resume is modified.
     */
    @UpdateTimestamp
    @Column(name = "last_updated")
    private Timestamp lastUpdated;

    /**
     * Constructor used by your current logic for creating and updating resumes.
     */
    public Resume(int userId, String objective, String education,
                  String experience, String skills, String projects) {
        this.userId = userId;
        this.objective = objective;
        this.education = education;
        this.experience = experience;
        this.skills = skills;
        this.projects = projects;
    }
}