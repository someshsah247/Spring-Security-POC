package com.learn.springsecurity.util;

import org.springframework.context.annotation.Configuration;

import static com.learn.springsecurity.constant.IConstantKeys.EMAIL_SUFFIX;
import static com.learn.springsecurity.constant.IConstantKeys.NAME_REGEX;

@Configuration
public class EmployeeValidationService {

    public String formatNameToEmail(String name) {
        // Check if the input is null or empty; if yes, return only the email suffix
        if (name == null || name.isEmpty()) {
            return EMAIL_SUFFIX;
        }

        // Remove all characters except letters (a-z, A-Z) and digits (0-9)
        // This removes spaces, quotes, and all special characters using regex:
        // [^a-zA-Z0-9] means "any character not a-z, A-Z, or 0-9"
        String cleaned = name.replaceAll(NAME_REGEX, "");

        // Convert the cleaned string to lowercase and append the email domain suffix
        return cleaned.toLowerCase() + EMAIL_SUFFIX;
    }
}
