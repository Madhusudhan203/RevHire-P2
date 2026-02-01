package com.revhire.repository;

import com.revhire.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for User entity.
 * Replaces the manual JDBC logic found in UserDAO.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Replaces the email check logic.
     * Used for registration to check if a user already exists.
     */
    Optional<User> findByEmail(String email);

    /**
     * Replaces the login logic.
     * Finds an active user with matching email and password.
     */
    Optional<User> findByEmailAndPasswordAndIsActiveTrue(String email, String password);

    /**
     * Replaces the security answer verification logic.
     * Used during the forgot password flow.
     */
    boolean existsByEmailAndSecurityAnswerAndIsActiveTrue(String email, String answer);
}