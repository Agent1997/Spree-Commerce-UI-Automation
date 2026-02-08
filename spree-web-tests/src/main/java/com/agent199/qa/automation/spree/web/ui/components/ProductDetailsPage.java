package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;
import com.agent199.qa.automation.spree.web.dto.ProductDetails;

public class ProductDetailsPage extends BaseUI {
    private final String sizeLocatorTemplate = "//*[@id='product-variant-picker']//label[@aria-label='%s']";

    private final Locator productName = Locator.xpath("//*[@data-editor-name='Name']/h1");
    private final Locator salePrice = Locator.xpath("//*[@data-editor-name='Price']//p[contains(@class,'text-danger')]");
    private final Locator regularPrice = Locator.xpath("//*[@data-editor-name='Price']//p[contains(@class,'line-through')]");
    private final Locator chooseSizeLocator = Locator.xpath("//*[@id='product-variant-picker']//legend[contains(.,'Please choose Size')]");
    private final Locator addToCartButton = Locator.xpath("(//*[@data-editor-name=\"Add To Cart\"]//button[@type='submit'])[1]");
    private final Locator productDescription = Locator.xpath("//div[contains(@class,'product-description')]/p");

    public ProductDetails getProductDetails(){
        getActions().waitVisible(productDescription, getWaitDuration());
        ProductDetails productDetails = new ProductDetails();
        productDetails.setName(getActions().text(productName));
        productDetails.setSalePrice(getActions().text(salePrice));
        productDetails.setRegularPrice(getActions().text(regularPrice));
        productDetails.setDescription(getActions().text(productDescription));
        return productDetails;
    }

    public ProductDetailsPage selectSize(String size){
        getActions().waitVisible(chooseSizeLocator, getWaitDuration());
        getActions().click(chooseSizeLocator);
        getActions().click(Locator.xpath(String.format(sizeLocatorTemplate, size.toUpperCase())));
        return this;
    }

    public Cart addToCart(){
        getActions().waitVisible(addToCartButton, getWaitDuration());
        getActions().click(addToCartButton);
        return new Cart();
    }

}
