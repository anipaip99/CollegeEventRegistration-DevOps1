package com.college.events;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RegistrationValidatorTest {
    @Test void acceptsValidDetails() { assertTrue(RegistrationValidator.isValid("Test Student", "student@example.com")); }
    @Test void rejectsBlankName() { assertFalse(RegistrationValidator.isValid("", "student@example.com")); }
    @Test void rejectsInvalidEmail() { assertFalse(RegistrationValidator.isValid("Test Student", "studentexample.com")); }
}
