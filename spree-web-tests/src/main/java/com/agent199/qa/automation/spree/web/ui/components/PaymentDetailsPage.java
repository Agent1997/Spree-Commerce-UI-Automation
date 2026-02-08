package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.platform.core.ui.UIAutomation;
import com.agent199.qa.automation.platform.core.ui.UIAutomationManager;
import com.agent199.qa.automation.spree.web.base.BaseUI;
import com.agent199.qa.automation.spree.web.dto.CardDetails;
import com.agent199.qa.automation.spree.web.dto.CustomerDetails;

public class PaymentDetailsPage extends BaseUI {
    private final Locator paymentFrame = Locator.xpath("(//iframe[@title='Secure payment input frame'])[1]");
    private final Locator cardPayment = Locator.id("card-tab");

    private final Locator cardNumberField = Locator.id("payment-numberInput");
    private final Locator paymentExpiryField = Locator.id("payment-expiryInput");
    private final Locator cvvField = Locator.id("payment-cvcInput");
    private final Locator emailField = Locator.id("payment-linkEmailInput");
    private final Locator mobileNumberField = Locator.id("payment-linkMobilePhoneInput");
    private final Locator fullName = Locator.id("payment-linkLegalNameInput");

    private final Locator payNowButton = Locator.id("checkout-payment-submit");
    private  final UIAutomation frame;

    public PaymentDetailsPage(){
        this.frame = UIAutomationManager.get().frame(paymentFrame);
    }

    public PaymentDetailsPage selectCardPayment(){
        frame.actions().waitVisible(cardPayment, getWaitDuration());
        frame.actions().click(cardPayment);
        return this;
    }

    public PaymentDetailsPage filloutCardDetails(CardDetails cardDetails){
        frame.actions().waitVisible(cardNumberField, getWaitDuration());
        if(cardDetails.getCardNumber() != null){
            frame.actions().type(cardNumberField, cardDetails.getCardNumber());
        }

        if(cardDetails.getExpiryDate() != null){
            frame.actions().type(paymentExpiryField, cardDetails.getExpiryDate());
        }

        if(cardDetails.getCvv() != null){
            frame.actions().type(cvvField, cardDetails.getCvv());
        }
        return this;
    }

    public PaymentDetailsPage filloutCustomerDetails(CustomerDetails customerDetails){
        frame.actions().waitVisible(emailField, getWaitDuration());
        if(customerDetails.getEmail() != null){
            frame.actions().type(emailField, customerDetails.getEmail());
        }

        if(customerDetails.getPhoneNumber() != null){
            frame.actions().type(mobileNumberField, customerDetails.getPhoneNumber());
        }

        if(customerDetails.getFirstName() != null && customerDetails.getLastName() != null){
            frame.actions().type(fullName, customerDetails.getFirstName() + " " + customerDetails.getLastName());
        }
        return this;
    }

    public OrderConfirmationPage payNow(){
        getActions().waitVisible(payNowButton, getWaitDuration());
        getActions().click(payNowButton);
        return new OrderConfirmationPage();
    }
}
