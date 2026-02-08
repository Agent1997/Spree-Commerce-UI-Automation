package com.agent199.qa.automation.platform.core.ui;

import java.util.Objects;

public class Locator {
    public enum Strategy {
        CSS,
        XPATH,
        TEXT,
        ID,
        ACCESSIBILITY_ID,
        TEST_ID,
        LABEL
    }

    private final Strategy strategy;
    private final String value;

    private Locator(Strategy strategy, String value) {
        this.strategy = Objects.requireNonNull(strategy);
        this.value = Objects.requireNonNull(value);
    }

    public Strategy strategy() { return strategy; }
    public String value() { return value; }

    public static Locator css(String css) { return new Locator(Strategy.CSS, css); }
    public static Locator xpath(String xpath) { return new Locator(Strategy.XPATH, xpath); }
    public static Locator text(String text) { return new Locator(Strategy.TEXT, text); }
    public static Locator id(String id) { return new Locator(Strategy.ID, id); }
    public static Locator accessibilityId(String id) {
        return new Locator(Strategy.ACCESSIBILITY_ID, id);
    }
    public static Locator testId(String testId) {return new Locator(Strategy.TEST_ID, testId);}
    public static Locator label(String label) {return new Locator(Strategy.LABEL, label);}

    @Override
    public String toString() {
        return strategy + ":" + value;
    }
}
