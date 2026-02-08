package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class OrderConfirmationPage extends BaseUI {
    private final Locator orderNumber = Locator.xpath("//p[contains(text(),'Order')]/strong");
    private final Locator container = Locator.id("checkout");

    public String getTextsInOrderConfirmationPage(){
        getActions().waitVisible(orderNumber, getWaitDuration());
        return getActions().text(container);
    }

    public String getOrderNumber(){
        getActions().waitVisible(orderNumber, getWaitDuration());
        return getActions().text(orderNumber);
    }
}
