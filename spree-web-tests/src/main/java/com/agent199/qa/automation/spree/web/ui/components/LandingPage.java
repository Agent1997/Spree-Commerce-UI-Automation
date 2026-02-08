package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class LandingPage extends BaseUI {

    private final Locator signUpSuccessSnackBar = Locator.xpath("//p[contains(normalize-space(),'Welcome! You have signed up successfully.')]");

    public String getSignUpSuccessMessage(){
        getActions().waitVisible(signUpSuccessSnackBar, getWaitDuration());
        return getActions().text(signUpSuccessSnackBar);
    }
}
