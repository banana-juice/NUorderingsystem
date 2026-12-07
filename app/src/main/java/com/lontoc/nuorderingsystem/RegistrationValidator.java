package com.lontoc.nuorderingsystem;

import java.util.regex.Pattern;

/** Pure-Java registration rules so they can be unit tested without a device. */
final class RegistrationValidator {

    static final int MIN_PASSWORD_LENGTH = 6;

    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$");

    // Philippine mobile number: 09 followed by 9 digits.
    private static final Pattern PH_MOBILE = Pattern.compile("09[0-9]{9}");

    private RegistrationValidator() {
    }

    /** A required field must not be null or empty (spaces only counts as empty). */
    static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    static boolean isValidEmail(String email) {
        return email != null && EMAIL.matcher(email).matches();
    }

    static boolean isValidContact(String contact) {
        return contact != null && PH_MOBILE.matcher(contact).matches();
    }

    static boolean isValidPassword(String password) {
        return password != null && password.length() >= MIN_PASSWORD_LENGTH;
    }

    static boolean passwordsMatch(String password, String confirm) {
        return password != null && password.equals(confirm);
    }
}
