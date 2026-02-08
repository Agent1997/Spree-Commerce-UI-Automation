package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class LoginDialog extends BaseUI {

    private final Locator emailField = Locator.id("user_email");
    private final Locator passwordField = Locator.id("user_password");
    private final Locator loginButton = Locator.id("login-button");
    private final Locator signUpButton = Locator.xpath("//a[normalize-space()='Sign Up']");

    public SignUpDialog openSignUpForm(){
        SignUpDialog signUpDialog = new SignUpDialog();
        getActions().waitVisible(signUpButton, getWaitDuration());
        for(int i = 0; i < 5; i++){
            getActions().click(signUpButton);
            if(signUpDialog.isDisplayed()){
                break;
            }
        }
      return signUpDialog;
    }

    public void loginUsing(String email, String password){
        getActions().waitVisible(emailField, getWaitDuration());
        getActions().waitVisible(passwordField, getWaitDuration());
        getActions().waitVisible(loginButton, getWaitDuration());
        getActions().click(emailField);
        getActions().type(emailField, email);
        getActions().click(passwordField);
        getActions().type(passwordField, password);
        getActions().click(loginButton);
    }

    public boolean isDisplayed(){
        return getActions().visible(emailField);
    }



}
