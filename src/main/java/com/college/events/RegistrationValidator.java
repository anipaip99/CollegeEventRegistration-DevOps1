package com.college.events;
public class RegistrationValidator {
    public static boolean isValid(String name, String email) {
        return name != null && !name.trim().isEmpty() && email != null && email.contains("@") && email.contains(".");
    }
}
