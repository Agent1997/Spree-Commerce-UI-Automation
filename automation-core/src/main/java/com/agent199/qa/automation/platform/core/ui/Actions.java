package com.agent199.qa.automation.platform.core.ui;

import java.time.Duration;

public interface Actions {
    void goTo(String url);
    void pressKey(Locator locator, String key);
    void back();
    void forward();
    void refresh();
    String currentUrl();
    String title();
    void click(Locator locator);
    void select(Locator locator, String visibleText);
    void type(Locator locator, String text);
    void clear(Locator locator);
    String text(Locator locator);
    boolean visible(Locator locator);
    boolean enabled(Locator locator);
    void waitVisible(Locator locator, Duration timeout);
    void waitHidden(Locator locator, Duration timeout);
    void waitEnabled(Locator locator, Duration timeout);
    void waitUrlContains(String partial, Duration timeout);
    void waitTextContains(Locator locator, String text, Duration timeout);
    Actions inFrame(Locator iframeLocator);
}
