package com.revhire.repository;

import com.revhire.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByJobSeekerIdOrderByAppliedDateDesc(int jobSeekerId);

    @Query("SELECT a FROM Application a WHERE a.jobId IN (SELECT j.id FROM Job j WHERE j.employerId = :employerId)")
    List<Application> findApplicationsByEmployerId(@Param("employerId") int employerId);

    boolean existsByJobIdAndJobSeekerId(int jobId, int jobSeekerId);

    // NEW DIRECT UPDATE LOGIC
    @Modifying
    @Transactional
    @Query("UPDATE Application a SET a.status = :status, a.feedback = :comment WHERE a.applicationId = :appId")
    int updateStatus(@Param("appId") int appId, @Param("status") String status, @Param("comment") String comment);
}