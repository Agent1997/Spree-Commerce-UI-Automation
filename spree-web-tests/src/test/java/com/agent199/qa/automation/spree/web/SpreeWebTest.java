package com.agent199.qa.automation.spree.web;

import com.agent199.qa.automation.platform.core.utils.RandomEmailGenerator;
import com.agent199.qa.automation.platform.core.utils.RandomPasswordGenerator;
import com.agent199.qa.automation.spree.web.dto.AddressDetails;
import com.agent199.qa.automation.spree.web.dto.CardDetails;
import com.agent199.qa.automation.spree.web.dto.CustomerDetails;
import com.agent199.qa.automation.spree.web.dto.ProductDetails;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Slf4j
public class SpreeWebTest {

    @Test
    void verifyPlacingAnOrder() {
        String testEmail = RandomEmailGenerator.generate();
        String password = RandomPasswordGenerator.generate(8);
        String productName = "Ripped T-Shirt";

        CustomerDetails customerDetails = new CustomerDetails();
        customerDetails.setFirstName("Juan");
        customerDetails.setLastName("Dela Cruz");
        customerDetails.setPhoneNumber("09123456789");
        customerDetails.setEmail(testEmail);

        AddressDetails addressDetails = new AddressDetails();
        addressDetails.setCountry("Philippines");
        addressDetails.setStreetAndHouseNumber("25 Boni Street");
        addressDetails.setCity("Mandaluyong City");
        addressDetails.setPostalCode("1603");

        CardDetails cardDetails = new CardDetails();
        cardDetails.setCardNumber("4242 4242 4242 4242");
        cardDetails.setExpiryDate("1230");
        cardDetails.setCvv("456");

        SpreeWeb.navigateTo().landingPage();
        SpreeWeb
                .menuBar()
                .openLoginDialog()
                .openSignUpForm()
                .signUpUsing(testEmail, password);

        SpreeWeb.menuBar().openMyAccountPage().logout();

        SpreeWeb.menuBar().openLoginDialog()
                .loginUsing(testEmail, password);

        SpreeWeb.menuBar().openProducts().selectProduct(productName).selectSize("M");

        ProductDetails productDetailsINProductDetailsScreen = SpreeWeb.productDetailsPage().getProductDetails();
        log.debug("productDetailsINProductDetailsScreen: {}", productDetailsINProductDetailsScreen);

        SpreeWeb.productDetailsPage()
                .addToCart()
                .checkout()
                .filloutShippingAddressDetails(addressDetails, customerDetails)
                .saveShippingAddressDetailsAndContinue()
                .saveDeliveryDetailsAndContinue()
                .selectCardPayment()
                .filloutCardDetails(cardDetails)
                .filloutCustomerDetails(customerDetails)
                .payNow();

        String confirmationScreenTexts = SpreeWeb.orderConfirmationPage()
                .getTextsInOrderConfirmationPage();
        log.debug("confirmationScreenTexts: {}", confirmationScreenTexts);
        String orderNumber = SpreeWeb.orderConfirmationPage().getOrderNumber();
        log.debug("orderNumber: {}", orderNumber);
        String checkoutSummaryTexts = SpreeWeb.checkoutSummary().getCheckoutSummaryTexts();
        log.debug("checkoutSummaryTexts: {}", checkoutSummaryTexts);

        //Verify order confirmation
        SpreeWeb.assertions().isTrue(!orderNumber.isEmpty(), "Order number is empty.");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(String.format("Thanks %s for your order!", customerDetails.getFirstName())), "Thank you text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("Your order is confirmed!"), "Order confirmation text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("When your order is ready, you will receive an email confirmation."), "Email confirmation text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains("Status Paid"), "Status text is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(customerDetails.getEmail()), "Email is not displayed in the order confirmation");
        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(
                "Shipping Address\n\n" + customerDetails.getFirstName() + " " + customerDetails.getLastName() + "\n" +
                        addressDetails.getStreetAndHouseNumber() + "\n" +
                        addressDetails.getCity() + ", " + addressDetails.getPostalCode() + "\n" +
                        addressDetails.getCountry() + "\n\n" + customerDetails.getPhoneNumber()
        ), "Shipping address is not correct in the order confirmation");

        SpreeWeb.assertions().isTrue(confirmationScreenTexts.contains(
                "Billing Address\n\n" + customerDetails.getFirstName() + " " + customerDetails.getLastName() + "\n" +
                        addressDetails.getStreetAndHouseNumber() + "\n" +
                        addressDetails.getCity() + ", " + addressDetails.getPostalCode() + "\n" +
                        addressDetails.getCountry() + "\n\n" + customerDetails.getPhoneNumber()
        ), "Billing address is not correct in the order confirmation");

        //Verify checkout summary
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains(String.format("Subtotal:\n%s", productDetailsINProductDetailsScreen.getSalePrice())),
                "Subtotal is not displayed correctly in the checkout summary");
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains("Shipping:\nFree"),
                "Shipping method is not displayed correctly in the checkout summary");
        SpreeWeb.assertions().isTrue(checkoutSummaryTexts.contains(String.format("Total\nUSD %s", productDetailsINProductDetailsScreen.getSalePrice())),
                "Total is not displayed correctly in the checkout summary");
    }
}
