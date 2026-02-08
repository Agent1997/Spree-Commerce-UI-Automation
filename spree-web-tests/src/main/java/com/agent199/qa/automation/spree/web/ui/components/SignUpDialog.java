package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class SignUpDialog extends BaseUI {

    private final Locator emailField = Locator.id("user_email");
    private final Locator pasdwordField = Locator.id("user_password");
    private final Locator pasdwordConfimationField = Locator.id("user_password_confirmation");
    private final Locator signUpButton = Locator.xpath("//input[@value='Sign Up']");

    public boolean isDisplayed(){
        return getActions().visible(signUpButton);
    }

    public void signUpUsing(String email, String password){
        getActions().waitVisible(signUpButton, getWaitDuration());
        getActions().click(emailField);
        getActions().type(emailField, email);
        getActions().click(pasdwordField);
        getActions().type(pasdwordField, password);
        getActions().click(pasdwordConfimationField);
        getActions().type(pasdwordConfimationField, password);
        getActions().click(signUpButton);
    }
}
