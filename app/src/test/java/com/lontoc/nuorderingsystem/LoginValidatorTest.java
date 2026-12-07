package com.lontoc.nuorderingsystem;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class LoginValidatorTest {

    @Test
    public void validCredentials_areAccepted() {
        assertTrue(LoginValidator.isValid("student", "12345"));
    }

    @Test
    public void wrongPassword_isRejected() {
        assertFalse(LoginValidator.isValid("student", "wrong"));
    }

    @Test
    public void wrongUsername_isRejected() {
        assertFalse(LoginValidator.isValid("teacher", "12345"));
    }

    @Test
    public void emptyFields_areRejected() {
        assertFalse(LoginValidator.isValid("", "12345"));
        assertFalse(LoginValidator.isValid("student", ""));
        assertFalse(LoginValidator.isValid("", ""));
    }

    @Test
    public void nullFields_areRejected() {
        assertFalse(LoginValidator.isValid(null, "12345"));
        assertFalse(LoginValidator.isValid("student", null));
    }

    @Test
    public void usernameIsCaseSensitive() {
        assertFalse(LoginValidator.isValid("Student", "12345"));
    }
}
