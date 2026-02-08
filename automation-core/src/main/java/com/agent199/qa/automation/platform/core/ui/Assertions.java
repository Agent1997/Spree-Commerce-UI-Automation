package com.agent199.qa.automation.platform.core.ui;

public interface Assertions {
    void isTrue(boolean condition, String message);
    void isFalse(boolean condition, String message);
    void equals(String actual, String expected, String message);
    void contains(String actual, String expectedSubstring, String message);
    void visible(Actions actions, Locator locator, String message);
    void enabled(Actions actions, Locator locator, String message);
    void fail(String message);
}
