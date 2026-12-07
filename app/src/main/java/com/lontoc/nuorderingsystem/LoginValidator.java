package com.lontoc.nuorderingsystem;

/** Pure-Java login rule so it can be unit tested without an Android device. */
final class LoginValidator {

    // Hardcoded credentials are for classroom demonstration only.
    static final String VALID_USERNAME = "student";
    static final String VALID_PASSWORD = "12345";

    private LoginValidator() {
    }

    /**
     * Returns true only when both credentials match. Null or empty values never match,
     * so empty fields are rejected the same way as wrong ones.
     */
    static boolean isValid(String username, String password) {
        return VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password);
    }
}
