package com.revhire.repository;

import com.revhire.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Integer> {
    // This replaces resumeExists(userId)
    boolean existsByUserId(int userId);
}