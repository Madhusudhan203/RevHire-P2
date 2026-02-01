package com.revhire.repository;

import com.revhire.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployerRepository extends JpaRepository<Company, Integer> {

    // Replaces: SELECT 1 FROM company WHERE employer_id = ?
    boolean existsByEmployerId(int employerId);
}