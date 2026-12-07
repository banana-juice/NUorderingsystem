package com.lontoc.nuorderingsystem;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class RegistrationValidatorTest {

    @Test
    public void requiredField_rejectsNullEmptyAndSpaces() {
        assertTrue(RegistrationValidator.isNotBlank("Juan Dela Cruz"));
        assertFalse(RegistrationValidator.isNotBlank(""));
        assertFalse(RegistrationValidator.isNotBlank("   "));
        assertFalse(RegistrationValidator.isNotBlank(null));
    }

    @Test
    public void email_acceptsValidAndRejectsInvalid() {
        assertTrue(RegistrationValidator.isValidEmail("jdelacruz@gmail.com"));
        assertTrue(RegistrationValidator.isValidEmail("juan.dela_cruz@students.national-u.edu.ph"));
        assertFalse(RegistrationValidator.isValidEmail("jdelacruz"));
        assertFalse(RegistrationValidator.isValidEmail("jdelacruz@gmail"));
        assertFalse(RegistrationValidator.isValidEmail("@gmail.com"));
        assertFalse(RegistrationValidator.isValidEmail(""));
        assertFalse(RegistrationValidator.isValidEmail(null));
    }

    @Test
    public void contact_requiresZeroNineAndNineDigits() {
        assertTrue(RegistrationValidator.isValidContact("09912345678"));
        assertFalse(RegistrationValidator.isValidContact("0991234567"));    // too short
        assertFalse(RegistrationValidator.isValidContact("099123456789"));  // too long
        assertFalse(RegistrationValidator.isValidContact("08912345678"));   // wrong prefix
        assertFalse(RegistrationValidator.isValidContact("0991234567a"));   // letter
        assertFalse(RegistrationValidator.isValidContact(null));
    }

    @Test
    public void password_requiresSixOrMoreCharacters() {
        assertTrue(RegistrationValidator.isValidPassword("secret"));
        assertFalse(RegistrationValidator.isValidPassword("12345"));
        assertFalse(RegistrationValidator.isValidPassword(""));
        assertFalse(RegistrationValidator.isValidPassword(null));
    }

    @Test
    public void passwords_mustMatchExactly() {
        assertTrue(RegistrationValidator.passwordsMatch("secret1", "secret1"));
        assertFalse(RegistrationValidator.passwordsMatch("secret1", "Secret1"));
        assertFalse(RegistrationValidator.passwordsMatch("secret1", ""));
        assertFalse(RegistrationValidator.passwordsMatch(null, null));
    }
}
