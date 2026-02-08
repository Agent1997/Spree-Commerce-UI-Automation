package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class Cart extends BaseUI {

    private Locator checkoutButton = Locator.xpath("//a[normalize-space()='Checkout']");

    public ShippingAddressDetailsPage checkout(){
        getActions().waitVisible(checkoutButton, getWaitDuration());
        getActions().click(checkoutButton);
        return new ShippingAddressDetailsPage();
    }
}
