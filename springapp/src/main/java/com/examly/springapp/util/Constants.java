package com.examly.springapp.util;

public class Constants {

    private Constants() {
    }

    public static final String AUTH_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String ROLE_CLAIM = "role";

    public static final String SUCCESS_REGISTER = "User registered successfully";
    public static final String SUCCESS_LOGIN = "Login successful";
    public static final String SUCCESS_PASSWORD_RESET = "Password reset successfully";
    public static final String SUCCESS_PASSWORD_CHANGED = "Password changed successfully";

    public static final String ERROR_USER_NOT_FOUND = "User not found";
    public static final String ERROR_APPLICANT_NOT_FOUND = "Applicant not found";
    public static final String ERROR_APPLICATION_NOT_FOUND = "Application not found";
    public static final String ERROR_NOTIFICATION_NOT_FOUND = "Notification not found";
    public static final String ERROR_INVALID_CREDENTIALS = "Invalid email or password";
    public static final String ERROR_EMAIL_EXISTS = "Email already registered";
}
