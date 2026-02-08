package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.platform.core.utils.ThreadSleep;
import com.agent199.qa.automation.spree.web.base.BaseUI;
import com.agent199.qa.automation.spree.web.navigation.BaseUrl;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

@Slf4j
public class MenuBar extends BaseUI {

    private final Locator accountIcon = Locator.xpath("//*[@aria-label='Open account panel']");
    private final Locator searchIcon = Locator.xpath("//class[text()='Search']");
    private final Locator searchBar = Locator.xpath("//*[@placeholder='Search'])");
    private final Locator shopAllMenuItem = Locator.xpath("(//a[@data-title='shop all' and contains(@href,'products')])[1]");

    public LoginDialog openLoginDialog(){
        LoginDialog loginDialog = new LoginDialog();
        for(int i = 0; i < 5; i++){
            getActions().waitVisible(accountIcon,getWaitDuration());
            getActions().click(accountIcon);
            ThreadSleep.sleep(Duration.ofSeconds(1));
            if(loginDialog.isDisplayed()){
                break;
            }
        }
        return loginDialog;
    }

    public MyAccountPage openMyAccountPage(){
        MyAccountPage accountPage = new MyAccountPage();
        for(int i = 0; i < 5; i++){
            getActions().waitVisible(accountIcon,getWaitDuration());
            getActions().click(accountIcon);
            ThreadSleep.sleep(Duration.ofSeconds(1));
            if(accountPage.isDisplayed()){
                break;
            }
        }
        return accountPage;
    }

    public void searchProduct(String search){
        getActions().waitVisible(searchIcon, getWaitDuration());
        getActions().click(searchIcon);
        getActions().waitVisible(searchBar, getWaitDuration());
        getActions().type(searchBar, search);
        getActions().pressKey(searchBar, "ENTER");
    }

    public ProductsPage openProducts(){
        getActions().waitVisible(shopAllMenuItem, getWaitDuration());
        getActions().click(shopAllMenuItem);
        return new ProductsPage();
    }
}
