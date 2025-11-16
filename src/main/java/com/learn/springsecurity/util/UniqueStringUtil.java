package com.learn.springsecurity.util;

import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;

@Configuration
public class UniqueStringUtil {
    private static final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generateUniqueString(String name, String mobile) {
        name = (name == null ? "" : name.trim());
        mobile = (mobile == null ? "" : mobile.replaceAll("\\D", ""));

        // Take first 3 chars of name or pad with 'X'
        String n = (name.length() >= 3) ? name.substring(0, 3) : String.format("%-3s", name).replace(' ', 'X');

        // Take first 2 digits of mobile or "00"
        String m = (mobile.length() >= 2) ? mobile.substring(0, 2) : "00";

        // Generate random 4-char string
        StringBuilder r = new StringBuilder(4);
        for (int i = 0; i < 4; i++) r.append(ALPHANUM.charAt(RANDOM.nextInt(ALPHANUM.length())));

        return (n + m + r.toString()).toUpperCase();
    }
}
