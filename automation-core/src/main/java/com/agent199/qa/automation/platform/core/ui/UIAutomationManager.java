package com.agent199.qa.automation.platform.core.ui;

import com.agent199.qa.automation.platform.core.config.Configs;
import com.agent199.qa.automation.platform.core.enums.EngineType;
import com.agent199.qa.automation.platform.core.ui.playwright.PlaywrightUIAutomation;

public class UIAutomationManager {
    private static final ThreadLocal<UIAutomation> ctx = new ThreadLocal<>();

    private UIAutomationManager() {}

    public static void init() {

        EngineType engineType = Configs.getConfig().getEngine();
        switch (engineType) {
            case PLAYWRIGHT -> ctx.set(new PlaywrightUIAutomation());
            default -> throw new RuntimeException(String.format("Engine %s not yet supported.", engineType));
        };
    }

    public static UIAutomation get(){
        return ctx.get();
    }

    public static void quit(){
        ctx.get().close();
        ctx.remove();
    }

    public static void reset() {
        UIAutomation ui = ctx.get();
        if (ui != null) {
            ui.resetContext();
        }
    }
}
