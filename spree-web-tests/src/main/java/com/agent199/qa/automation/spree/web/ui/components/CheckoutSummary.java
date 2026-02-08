package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class CheckoutSummary extends BaseUI {

    private final Locator checkoutSummaryContainer = Locator.id("checkout_summary");

    public String getCheckoutSummaryTexts(){
        getActions().waitVisible(checkoutSummaryContainer, getWaitDuration());
        return getActions().text(checkoutSummaryContainer);
    }
}
