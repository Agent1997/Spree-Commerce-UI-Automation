package com.agent199.qa.automation.platform.core.ui.playwright;

import com.agent199.qa.automation.platform.core.config.Configs;
import com.agent199.qa.automation.platform.core.enums.BrowserName;
import com.agent199.qa.automation.platform.core.enums.ExecutionMode;
import com.agent199.qa.automation.platform.core.ui.Actions;
import com.agent199.qa.automation.platform.core.ui.Assertions;
import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.platform.core.ui.UIAutomation;
import com.microsoft.playwright.*;


import java.util.List;

public class PlaywrightUIAutomation implements UIAutomation {


    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private Actions actions;
    private Assertions assertions;

    public PlaywrightUIAutomation() {
        this.playwright = Playwright.create();

        BrowserType.LaunchOptions opts = new BrowserType.LaunchOptions();
        opts.setHeadless(Configs.getConfig().getExecutionMode() == ExecutionMode.HEADLESS);
        opts.setArgs(List.of("--start-maximized"));

        BrowserName browserName = Configs.getConfig().getBrowser();

        this.browser = switch (browserName) {
            case FIREFOX -> playwright.firefox().launch(opts);
            case CHROME -> playwright.chromium().launch(opts);
            default -> throw new RuntimeException(String.format("Browser not configured: %s", browserName));
        };

        this.context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        this.page = context.newPage();

        page.setDefaultTimeout(Configs.getConfig().getDefaultTimeout().doubleValue());
        page.setDefaultNavigationTimeout(Configs.getConfig().getNavigationTimeout().doubleValue());

        com.microsoft.playwright.assertions.PlaywrightAssertions
                .setDefaultAssertionTimeout(Configs.getConfig().getDefaultTimeout());

        this.actions = new PlaywrightActions(page);
        this.assertions = new PlaywrightAssertions();
    }

    private PlaywrightUIAutomation(Playwright playwright,
                                   Browser browser,
                                   BrowserContext context,
                                   Page page,
                                   Actions actions,
                                   Assertions assertions) {
        this.playwright = playwright;
        this.browser = browser;
        this.context = context;
        this.page = page;
        this.actions = actions;
        this.assertions = assertions;
    }

    @Override
    public Actions actions() {
        return actions;
    }

    @Override
    public Assertions assertions() {
        return assertions;
    }

    @Override
    public synchronized void resetContext() {
        try { page.close(); } catch (Exception ignored) {}
        try { context.close(); } catch (Exception ignored) {}

        this.context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null)
        );
        this.page = context.newPage();

        page.setDefaultTimeout(Configs.getConfig().getDefaultTimeout().doubleValue());
        page.setDefaultNavigationTimeout(Configs.getConfig().getNavigationTimeout().doubleValue());

        this.actions = new PlaywrightActions(page);
        this.assertions = new PlaywrightAssertions();
    }

    @Override
    public UIAutomation frame(Locator iframeLocator) {
        if (!(this.actions instanceof PlaywrightActions)) {
            throw new IllegalStateException("PlaywrightUIAutomation expects PlaywrightActions implementation.");
        }

        Actions frameActions = this.actions.inFrame(iframeLocator);

        return new PlaywrightUIAutomation(
                this.playwright,
                this.browser,
                this.context,
                this.page,
                frameActions,
                assertions
        );
    }

    @Override
    public void close() {
        try {
            page.close();
        } catch (Exception ignored) {
        }
        try {
            context.close();
        } catch (Exception ignored) {
        }
        try {
            browser.close();
        } catch (Exception ignored) {
        }
        try {
            playwright.close();
        } catch (Exception ignored) {
        }
    }
}
