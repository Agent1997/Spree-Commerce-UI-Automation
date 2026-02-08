package com.agent199.qa.automation.platform.core.enums;

public enum BrowserName {

    CHROME,
    FIREFOX;

    public static BrowserName fromString(String value) {
        try {
            return BrowserName.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid browser: " + value);
        }
    }
}
