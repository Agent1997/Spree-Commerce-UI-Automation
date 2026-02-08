package com.agent199.qa.automation.spree.web.navigation;

import com.agent199.qa.automation.spree.web.base.BaseUI;

public class Navigation extends BaseUI {


    public void landingPage(){
        getActions().goTo(BaseUrl.get());
    }
}
