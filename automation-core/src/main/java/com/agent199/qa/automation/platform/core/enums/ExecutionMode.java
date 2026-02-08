package com.agent199.qa.automation.platform.core.enums;

public enum ExecutionMode {
    HEADED,
    HEADLESS;

    public static ExecutionMode fromString(String value) {
        try {
            return ExecutionMode.valueOf(value.trim().toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid execution mode: " + value);
        }
    }
}
