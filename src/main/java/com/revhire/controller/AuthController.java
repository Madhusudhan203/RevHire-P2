package com.revhire.controller;

import com.revhire.exception.DuplicateEmailException;
import com.revhire.exception.InvalidCredentialsException;
import com.revhire.model.User;
import com.revhire.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;


@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    public boolean registerJobSeeker(
            String email, String password, String confirmPassword,
            String question, String answer
    ) throws DuplicateEmailException {
        if (!password.equals(confirmPassword)) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        // Map inputs to the User model
        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("JOB_SEEKER");
        user.setSecurityQuestion(question);
        user.setSecurityAnswer(answer);

        return authService.registerJobSeeker(email,password,question,answer);
    }

    public boolean registerEmployer(
            String email, String password, String confirmPassword,
            String question, String answer
    ) throws DuplicateEmailException {
        if (!password.equals(confirmPassword)) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("EMPLOYER");
        user.setSecurityQuestion(question);
        user.setSecurityAnswer(answer);

        return authService.registerEmployer(email,password,question,answer);
    }

    public User login(String email, String password) throws InvalidCredentialsException {
        if (email.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Email and password required");
        }
        return authService.login(email, password);
    }


    public boolean changePassword(
            int userId, String oldPwd, String newPwd, String confirmPwd
    ) {
        if (!newPwd.equals(confirmPwd)) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        return authService.changePassword(userId, oldPwd, newPwd);
    }

    public boolean resetPassword(String email, String newPwd, String confirmPwd) {
        if (!newPwd.equals(confirmPwd)) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        return authService.resetPassword(email, newPwd);
    }

    public boolean verifySecurityAnswer(String email, String answer) {
        return authService.verifySecurityAnswer(email, answer);
    }
}