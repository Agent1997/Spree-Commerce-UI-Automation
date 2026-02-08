package com.agent199.qa.automation.spree.web.base;

import com.agent199.qa.automation.platform.core.config.Configs;
import com.agent199.qa.automation.platform.core.ui.Actions;
import com.agent199.qa.automation.platform.core.ui.UIAutomation;
import com.agent199.qa.automation.platform.core.ui.UIAutomationManager;
import lombok.Getter;

import java.time.Duration;

public class BaseUI {
    @Getter
    private final Actions actions;
    @Getter
    private final Duration waitDuration;

    protected BaseUI(){
        this.actions = UIAutomationManager.get().actions();
        this.waitDuration = Duration.ofMillis(Configs.getConfig().getDefaultTimeout());

    }
}
