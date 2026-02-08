package com.agent199.qa.automation.spree.web;

import com.agent199.qa.automation.platform.core.ui.Assertions;
import com.agent199.qa.automation.platform.core.ui.UIAutomationManager;
import com.agent199.qa.automation.spree.web.navigation.Navigation;
import com.agent199.qa.automation.spree.web.ui.components.*;

public class SpreeWeb{

    public static Assertions assertions(){
        return UIAutomationManager.get().assertions();
    }

    public static Navigation navigateTo(){
        return new Navigation();
    }

    public static MenuBar menuBar(){
        return new MenuBar();
    }

    public static SignUpDialog signUpDialog(){
        return new SignUpDialog();
    }

    public static LandingPage landingPage(){
        return new LandingPage();
    }

    public static LoginDialog loginDialog(){
        return new LoginDialog();
    }

    public static ProductsPage productsPage(){
        return new ProductsPage();
    }

    public static ProductDetailsPage productDetailsPage(){
        return new ProductDetailsPage();
    }

    public static Cart cart(){
        return new Cart();
    }

    public static ShippingAddressDetailsPage shippingAddressDetailsPage(){
        return new ShippingAddressDetailsPage();
    }

    public static PaymentDetailsPage paymentDetailsPage(){
        return new PaymentDetailsPage();
    }

    public static OrderConfirmationPage orderConfirmationPage(){
        return new OrderConfirmationPage();
    }

    public static CheckoutSummary checkoutSummary(){
        return new CheckoutSummary();
    }

    public static String currentUrl(){
        return UIAutomationManager.get().actions().currentUrl();
    }



}
