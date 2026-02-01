//package com.revhire.repository;
//
//import com.revhire.model.Job;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import java.util.List;
//
//@Repository
//public interface JobRepository extends JpaRepository<Job, Integer> {
//
//    /**
//     * Finds all jobs with a specific status (e.g., 'OPEN').
//     */
//    List<Job> findByStatus(String status);
//
//    /**
//     * Search by Title and Location.
//     * Note: Use 'JobTitle' if your entity field is private String jobTitle;
//     */
//    List<Job> findByJobTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndStatus(
//            String jobTitle, String location, String status);
//
//    /**
//     * Search by Title, Location, and Experience limit.
//     */
//    List<Job> findByJobTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndExperienceRequiredLessThanEqualAndStatus(
//            String jobTitle, String location, Integer experience, String status);
//
//    /**
//     * Custom Query to find Jobs by Company Name.
//     * This joins the Job table with the User table (where role is EMPLOYER)
//     * and filters by the employer's company name/email.
//     */
//    @Query("SELECT j FROM Job j WHERE j.status = 'OPEN' AND j.employerId IN " +
//            "(SELECT u.userId FROM User u WHERE u.role = 'EMPLOYER' AND u.email LIKE %:company%)")
//    List<Job> findJobsByCompanyName(@Param("company") String company);
//
//    /**
//     * Finds all jobs posted by a specific employer.
//     */
//    List<Job> findByEmployerId(int employerId);
//}

package com.revhire.repository;

import com.revhire.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {

    /**
     * Matches the 'status' field in Job entity.
     */
    List<Job> findByStatus(String status);

    /**
     * Matches 'title', 'location', and 'status' fields.
     */
    List<Job> findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndStatus(
            String title, String location, String status);

    /**
     * Matches 'title', 'location', 'experienceRequired', and 'status' fields.
     */
    List<Job> findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCaseAndExperienceRequiredLessThanEqualAndStatus(
            String title, String location, Integer experience, String status);

    /**
     * Custom Query to find Jobs by Company Name via Employer Email.
     */
    @Query("SELECT j FROM Job j WHERE j.status = 'OPEN' AND j.employerId IN " +
            "(SELECT u.userId FROM User u WHERE u.role = 'EMPLOYER' AND u.email LIKE %:company%)")
    List<Job> findJobsByCompanyName(@Param("company") String company);
}