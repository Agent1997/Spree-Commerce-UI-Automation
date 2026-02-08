package com.agent199.qa.automation.platform.core.ui.playwright;

import com.agent199.qa.automation.platform.core.ui.Actions;
import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.platform.core.utils.ThreadSleep;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.time.Duration;

public class PlaywrightActions implements Actions {

    private final Page page;

    private final FrameLocator frame;

    public PlaywrightActions(Page page) {
        this(page, null);
    }

    private PlaywrightActions(Page page, FrameLocator frame) {
        this.page = page;
        this.frame = frame;
    }

    @Override
    public void goTo(String url) {
        ensureStability();
        page.navigate(url);
        page.waitForLoadState();
    }

    @Override
    public void pressKey(Locator locator, String key) {
        ensureStability();
        pw(locator).press(key);
    }

    @Override
    public void back() {
        ensureStability();
        page.goBack();
    }

    @Override
    public void forward() {
        ensureStability();
        page.goForward();
    }

    @Override
    public void refresh() {
        ensureStability();
        page.reload();
    }

    @Override
    public String currentUrl() {
        ensureStability();
        return page.url();
    }

    @Override
    public String title() {
        ensureStability();
        return page.title();
    }

    @Override
    public void click(Locator locator) {
        ensureStability();
        pw(locator).click();
    }

    @Override
    public void select(Locator locator, String visibleText) {
        ensureStability();
        pw(locator).selectOption(visibleText);
    }

    @Override
    public void type(Locator locator, String text) {
        ensureStability();
        pw(locator).fill(text);
    }

    @Override
    public void clear(Locator locator) {
        ensureStability();
        pw(locator).fill("");
    }

    @Override
    public String text(Locator locator) {
        ensureStability();
        return pw(locator).innerText();
    }

    @Override
    public boolean visible(Locator locator) {
        ensureStability();
        return pw(locator).isVisible();
    }

    @Override
    public boolean enabled(Locator locator) {
        ensureStability();
        return pw(locator).isEnabled();
    }

    @Override
    public void waitVisible(Locator locator, Duration timeout) {
        ensureStability();
        pw(locator).waitFor(new com.microsoft.playwright.Locator.WaitForOptions()
                .setTimeout(timeout.toMillis())
                .setState(WaitForSelectorState.VISIBLE));
    }

    @Override
    public void waitHidden(Locator locator, Duration timeout) {
        ensureStability();
        pw(locator).waitFor(new com.microsoft.playwright.Locator.WaitForOptions()
                .setTimeout(timeout.toMillis())
                .setState(WaitForSelectorState.HIDDEN));
    }

    @Override
    public void waitEnabled(Locator locator, Duration timeout) {
        ensureStability();
        long end = System.currentTimeMillis() + timeout.toMillis();
        while (System.currentTimeMillis() < end) {
            if (enabled(locator)) return;
            sleep(200);
        }
        throw new AssertionError("Element not enabled within " + timeout.toMillis() + "ms: " + locator);
    }

    @Override
    public void waitUrlContains(String partial, Duration timeout) {
        ensureStability();
        page.waitForURL("**" + partial + "**",
                new Page.WaitForURLOptions().setTimeout(timeout.toMillis()));
    }

    @Override
    public void waitTextContains(Locator locator, String text, Duration timeout) {
        ensureStability();
        long end = System.currentTimeMillis() + timeout.toMillis();
        while (System.currentTimeMillis() < end) {
            String actual = "";
            try {
                actual = this.text(locator);
            } catch (Exception ignored) {}
            if (actual != null && actual.contains(text)) return;
            sleep(200);
        }
        throw new AssertionError("Text not found within " + timeout.toMillis() +
                "ms. expectedContains=[" + text + "] locator=" + locator);
    }

    // ✅ NEW: frame support
    @Override
    public Actions inFrame(Locator iframeLocator) {
        ensureStability();

        FrameLocator next = (frame == null)
                ? page.frameLocator(toFrameSelector(iframeLocator))
                : frame.frameLocator(toFrameSelector(iframeLocator));

        return new PlaywrightActions(page, next);
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    com.microsoft.playwright.Locator pw(Locator locator) {
        if (frame == null) {
            return fromPage(locator);
        }
        return fromFrame(locator);
    }

    private com.microsoft.playwright.Locator fromPage(Locator locator) {
        return switch (locator.strategy()) {
            case CSS -> page.locator(locator.value());
            case XPATH -> page.locator("xpath=" + locator.value());
            case TEXT -> page.getByText(locator.value());
            case ID -> page.locator("#" + locator.value());
            case ACCESSIBILITY_ID -> page.locator("[aria-label='" + locator.value() + "']");
            case TEST_ID -> page.getByTestId(locator.value());
            case LABEL -> page.getByLabel(locator.value());
        };
    }

    private com.microsoft.playwright.Locator fromFrame(Locator locator) {
        return switch (locator.strategy()) {
            case CSS -> frame.locator(locator.value());
            case XPATH -> frame.locator("xpath=" + locator.value());
            case TEXT -> frame.getByText(locator.value());
            case ID -> frame.locator("#" + locator.value());
            case ACCESSIBILITY_ID -> frame.locator("[aria-label='" + locator.value() + "']");
            case TEST_ID -> frame.getByTestId(locator.value());
            case LABEL -> frame.getByLabel(locator.value());
        };
    }

    private static String toFrameSelector(Locator iframeLocator) {
        return switch (iframeLocator.strategy()) {
            case CSS -> iframeLocator.value();
            case XPATH -> "xpath=" + iframeLocator.value();
            case ID -> "#" + iframeLocator.value();
            case TEST_ID -> "[data-testid='" + iframeLocator.value() + "']";
            default -> throw new IllegalArgumentException(
                    "Iframe locator must be CSS/XPATH/ID/TEST_ID. Got: " + iframeLocator
            );
        };
    }

    private void ensureStability() {
        // For Demo purposes only
        ThreadSleep.sleep(Duration.ofSeconds(1));
    }
}
