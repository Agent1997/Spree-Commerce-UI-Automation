package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class MyAccountPage extends BaseUI {

    private final Locator myAccountLabel = Locator.xpath("//h1[normalize-space()='My Account']");
    private final Locator orderAndReturnAccountMenuOption = Locator.xpath("//a[normalize-space()='Orders & Returns']");
    private final Locator logoutAccountMenuOption = Locator.xpath("//button[normalize-space()='Log out']");

    public boolean isDisplayed(){
        return getActions().visible(myAccountLabel) && getActions().visible(orderAndReturnAccountMenuOption);
    }

    public void logout(){
        getActions().waitVisible(logoutAccountMenuOption, getWaitDuration());
        getActions().click(logoutAccountMenuOption);
    }
}
