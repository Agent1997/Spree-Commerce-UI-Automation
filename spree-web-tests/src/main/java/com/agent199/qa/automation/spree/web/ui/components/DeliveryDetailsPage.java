package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class DeliveryDetailsPage extends BaseUI {
    private final Locator saveAndContinueButton = Locator.xpath("//button[normalize-space()='Save and Continue']");

    public PaymentDetailsPage saveDeliveryDetailsAndContinue(){
        getActions().waitVisible(saveAndContinueButton, getWaitDuration());
        getActions().click(saveAndContinueButton);
        return new PaymentDetailsPage();
    }
}
