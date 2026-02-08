package com.agent199.qa.automation.platform.core.ui.playwright;

import com.agent199.qa.automation.platform.core.ui.Actions;
import com.agent199.qa.automation.platform.core.ui.Assertions;
import com.agent199.qa.automation.platform.core.ui.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PlaywrightAssertions implements Assertions {
    @Override
    public void isTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    @Override
    public void isFalse(boolean condition, String message) {
        if (condition) throw new AssertionError(message);
    }

    @Override
    public void equals(String actual, String expected, String message) {
        if (actual == null && expected == null) return;
        if (actual == null || expected == null || !actual.equals(expected)) {
            throw new AssertionError(message + " | expected=[" + expected + "] actual=[" + actual + "]");
        }
    }

    @Override
    public void contains(String actual, String expectedSubstring, String message) {
        if (actual == null || expectedSubstring == null || !actual.contains(expectedSubstring)) {
            throw new AssertionError(message + " | expected to contain=[" + expectedSubstring + "] actual=[" + actual + "]");
        }
    }

    @Override
    public void visible(Actions actions, Locator locator, String message) {
        PlaywrightActions pw = requirePlaywrightActions(actions);
        com.microsoft.playwright.Locator pwLocator = pw.pw(locator);

        try {
            // Docs-style: assertThat(locator).isVisible();
            assertThat(pwLocator).isVisible();
        } catch (AssertionError e) {
            throw new AssertionError(message + " | " + e.getMessage(), e);
        }
    }

    @Override
    public void enabled(Actions actions, Locator locator, String message) {
        PlaywrightActions pw = requirePlaywrightActions(actions);
        com.microsoft.playwright.Locator pwLocator = pw.pw(locator);

        try {
            assertThat(pwLocator).isEnabled();
        } catch (AssertionError e) {
            throw new AssertionError(message + " | " + e.getMessage(), e);
        }
    }

    @Override
    public void fail(String message) {
        throw new AssertionError(message);
    }

    private static PlaywrightActions requirePlaywrightActions(Actions actions) {
        if (actions instanceof PlaywrightActions pw) return pw;
        throw new IllegalArgumentException(
                "PlaywrightAssertionsImpl requires PlaywrightActions, got: " + actions.getClass().getName()
        );
    }
}
