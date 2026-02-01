package com.revhire.RevHire_P2;

import com.revhire.model.User;
import com.revhire.service.AuthService;
import com.revhire.exception.InvalidCredentialsException;
import com.revhire.exception.DuplicateEmailException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional // This rolls back the database after each test so it stays clean
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Test
    public void testRegisterUserWithDuplicateEmail() throws DuplicateEmailException {
        // First registration
        authService.registerJobSeeker("duplicate@example.com", "pass1", "Q1", "A1");

        // Second registration with same email should throw exception
        assertThrows(DuplicateEmailException.class, () -> {
            authService.registerJobSeeker("duplicate@example.com", "pass2", "Q2", "A2");
        });
    }

    @Test
    public void testLoginSuccess() throws Exception {
        // Arrange: Register a user first
        String email = "jane@example.com";
        String password = "password456";
        authService.registerEmployer(email, password, "Question", "Answer");

        // Act: Try to login
        User user = authService.login(email, password);

        // Assert
        assertNotNull(user, "Login should return a valid user object");
        assertEquals(email, user.getEmail(), "Email should match");
    }

    @Test
    public void testLoginWithWrongPassword() throws DuplicateEmailException {
        // Arrange: Register a user
        String email = "bob@example.com";
        authService.registerJobSeeker(email, "correctPass", "Q", "A");

        // Act & Assert: Expecting an exception for wrong password
        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login(email, "wrongPass");
        });
    }
}