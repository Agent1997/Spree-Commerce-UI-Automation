package com.agent199.qa.automation.platform.core.enums;

public enum EngineType {
    PLAYWRIGHT,
    SELENIUM,
    APPIUM;

    public static EngineType fromString(String value) {
        try {
            return EngineType.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid Engine: " + value);
        }
    }
}
