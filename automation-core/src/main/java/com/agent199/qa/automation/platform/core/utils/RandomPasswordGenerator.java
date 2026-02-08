package com.agent199.qa.automation.platform.core.utils;

import java.security.SecureRandom;

public class RandomPasswordGenerator {
    private static final SecureRandom RANDOM = new SecureRandom();

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{}";

    private static final String ALL = LOWER + UPPER + DIGITS + SYMBOLS;

    private RandomPasswordGenerator() {}

    public static String generate(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Password length must be >= 8");
        }

        StringBuilder sb = new StringBuilder(length);

        sb.append(pick(LOWER));
        sb.append(pick(UPPER));
        sb.append(pick(DIGITS));
        sb.append(pick(SYMBOLS));

        for (int i = 4; i < length; i++) {
            sb.append(pick(ALL));
        }

        return shuffle(sb.toString());
    }

    private static char pick(String chars) {
        return chars.charAt(RANDOM.nextInt(chars.length()));
    }

    private static String shuffle(String input) {
        char[] chars = input.toCharArray();
        for (int i = chars.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            char tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
        }
        return new String(chars);
    }
}
