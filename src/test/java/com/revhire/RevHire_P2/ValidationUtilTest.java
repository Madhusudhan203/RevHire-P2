package com.revhire.RevHire_P2;

import com.revhire.util.ValidationUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidationUtilTest {

    @Test
    void testEmailValidation() {
        assertTrue(ValidationUtil.isValidEmail("test@gmail.com"));
        assertFalse(ValidationUtil.isValidEmail("invalid-email"));
        assertFalse(ValidationUtil.isValidEmail(null));
    }

    @Test
    void testPasswordStrength() {
        // Assuming your regex requires 8 chars, 1 letter, 1 number
        assertTrue(ValidationUtil.isStrongPassword("Pass12345"));
        assertFalse(ValidationUtil.isStrongPassword("short"));
    }

    @Test
    void testSalaryRange() {
        assertTrue(ValidationUtil.isValidSalaryRange(10000, 20000));
        assertFalse(ValidationUtil.isValidSalaryRange(50000, 20000));
    }
}