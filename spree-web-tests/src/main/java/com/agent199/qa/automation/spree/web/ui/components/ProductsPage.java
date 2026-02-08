package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;

public class ProductsPage extends BaseUI {

    private final String productLocatorTemplate = " //h3[normalize-space()='%s']";

    public ProductDetailsPage selectProduct(String productName){
        Locator locator = Locator.xpath(String.format(productLocatorTemplate, productName));;
        getActions().waitVisible(locator, getWaitDuration());
        getActions().click(locator);
        return new ProductDetailsPage();
    }
}
