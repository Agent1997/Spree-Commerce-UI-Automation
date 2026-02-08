package com.agent199.qa.automation.platform.core.utils;

import java.security.SecureRandom;

public class RandomEmailGenerator {
    private static final String DEFAULT_DOMAIN = "gmail.com";

    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";

    private static final SecureRandom RANDOM = new SecureRandom();

    private RandomEmailGenerator() {}

    public static String generate() {
        return generate(DEFAULT_DOMAIN);
    }

    public static String generate(String domain) {
        if (domain == null || domain.trim().isEmpty()) {
            throw new IllegalArgumentException("Email domain must not be null or blank");
        }

        String prefix = "test";
        String lettersPart = randomLetters(6);   // more letters
        String digitsPart = randomDigits(3);    // fewer digits
        String timestamp = String.valueOf(System.currentTimeMillis());

        return prefix + lettersPart + digitsPart + timestamp + "@" + domain;
    }

    private static String randomLetters(int length) {
        return randomFrom(LETTERS, length);
    }

    private static String randomDigits(int length) {
        return randomFrom(DIGITS, length);
    }

    private static String randomFrom(String chars, int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(RANDOM.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
