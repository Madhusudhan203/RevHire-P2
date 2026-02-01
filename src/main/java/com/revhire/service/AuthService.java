package com.revhire.service;

import com.revhire.exception.DuplicateEmailException;
import com.revhire.exception.InvalidCredentialsException;
import com.revhire.model.User;
import com.revhire.repository.UserRepository;
import com.revhire.util.PasswordUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private static final Logger logger = LogManager.getLogger(AuthService.class);

    @Autowired
    private UserRepository userRepository;

    /**
     * Registers a new Job Seeker using JPA.
     * Replaces manual SQL INSERT logic.
     */
    public boolean registerJobSeeker(String email, String password, String question, String answer) throws DuplicateEmailException {
        logger.info("Registering Job Seeker with email: {}", email);
        return register(email, password, "JOB_SEEKER", question, answer);
    }

    /**
     * Registers a new Employer using JPA.
     * Replaces manual SQL INSERT logic.
     */
    public boolean registerEmployer(String email, String password, String question, String answer) throws DuplicateEmailException {
        logger.info("Registering Employer with email: {}", email);
        return register(email, password, "EMPLOYER", question, answer);
    }

    /**
     * Modified registration logic using DuplicateEmailException and PasswordUtil.
     */
    private boolean register(String email, String password, String role, String question, String answer) {
        // 1. Check if email already exists using Repository
        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmailException(email);
        }

        User user = new User();
        user.setEmail(email);

        // 2. Use PasswordUtil to hash the password before saving
        user.setPassword(PasswordUtil.hashPassword(password));

        user.setRole(role);
        user.setSecurityQuestion(question);
        user.setSecurityAnswer(answer);
        user.setActive(true);

        // 3. Save entity to database
        userRepository.save(user);
        return true;
    }

    /**
     * Authenticates user credentials.
     * Modified to hash the input password first to match the stored hash.
     */
    public User login(String email, String password) throws InvalidCredentialsException {
        logger.info("Login attempt for email: {}", email);

        // 1. Hash the incoming plain-text password to compare it with the DB hash
        String hashedInput = PasswordUtil.hashPassword(password);

        // 2. Query the database for the active user with matching email and hashed password
        return userRepository.findByEmailAndPasswordAndIsActiveTrue(email, hashedInput)
                .orElseThrow(InvalidCredentialsException::new);
    }

    /**
     * Changes password using JPA's dirty checking (find and save).
     */
    public boolean changePassword(int userId, String oldPwd, String newPwd) {
        logger.info("Password change attempt for userId: {}", userId);
        Optional<User> userOpt = userRepository.findById(userId);

        if (userOpt.isPresent() && userOpt.get().getPassword().equals(oldPwd)) {
            User user = userOpt.get();
            user.setPassword(newPwd);
            userRepository.save(user);
            return true;
        }

        logger.warn("Password change failed for userId: {}", userId);
        return false;
    }

    /**
     * Verifies security answer using Repository existence check.
     */
    public boolean verifySecurityAnswer(String email, String answer) {
        logger.info("Verifying security answer for email: {}", email);
        return userRepository.existsByEmailAndSecurityAnswerAndIsActiveTrue(email, answer);
    }

    /**
     * Resets password for forgot password flow.
     */
    public boolean resetPassword(String email, String newPassword) {
        logger.info("Resetting password for email: {}", email);
        return userRepository.findByEmail(email).map(user -> {
            user.setPassword(newPassword);
            userRepository.save(user);
            return true;
        }).orElse(false);
    }
}