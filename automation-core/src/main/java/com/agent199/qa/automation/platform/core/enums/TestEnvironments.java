package com.agent199.qa.automation.platform.core.enums;

public enum TestEnvironments {
    PROD,
    UAT;

    public static TestEnvironments fromString(String value) {
        try {
            return TestEnvironments.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid environment: " + value);
        }
    }
}
