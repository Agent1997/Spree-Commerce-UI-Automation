package com.agent199.qa.automation.spree.web.ui.components;

import com.agent199.qa.automation.platform.core.ui.Locator;
import com.agent199.qa.automation.spree.web.base.BaseUI;
import com.agent199.qa.automation.spree.web.dto.AddressDetails;
import com.agent199.qa.automation.spree.web.dto.CustomerDetails;

public class ShippingAddressDetailsPage extends BaseUI {
    private final Locator email = Locator.xpath("//div[normalize-space()='Account']/following-sibling::div/p[2]");
    private final Locator countrySelector = Locator.id("order_ship_address_attributes_country_id");
    private final Locator firstName = Locator.id("order_ship_address_attributes_firstname");
    private final Locator lastName = Locator.id("order_ship_address_attributes_lastname");
    private final Locator streetAndHouseNumber = Locator.id("order_ship_address_attributes_address1");
    private final Locator city = Locator.id("order_ship_address_attributes_city");
    private final Locator postalCode = Locator.id("order_ship_address_attributes_zipcode");
    private final Locator phone = Locator.id("order_ship_address_attributes_phone");
    private final Locator saveAndContinueButton = Locator.xpath("//button[normalize-space()='Save and Continue']");


    public ShippingAddressDetailsPage filloutShippingAddressDetails(AddressDetails addressDetails, CustomerDetails customerDetails){
        getActions().waitVisible(firstName, getWaitDuration());
        if(addressDetails.getCountry() != null){
            getActions().select(countrySelector, addressDetails.getCountry());
        }

        if(customerDetails.getFirstName() != null){
            getActions().type(firstName, customerDetails.getFirstName());
        }

        if(customerDetails.getLastName() != null){
            getActions().type(lastName, customerDetails.getLastName());
        }

        if(addressDetails.getStreetAndHouseNumber() != null){
            getActions().type(streetAndHouseNumber, addressDetails.getStreetAndHouseNumber());
            getActions().click(firstName);
        }

        if(addressDetails.getCity() != null){
            getActions().type(city, addressDetails.getCity());
        }

        if(addressDetails.getPostalCode() != null){
            getActions().type(postalCode, addressDetails.getPostalCode());
        }

        if(customerDetails.getPhoneNumber() != null){
            getActions().type(phone, customerDetails.getPhoneNumber());
        }

        return this;
    }

    public DeliveryDetailsPage saveShippingAddressDetailsAndContinue(){
        getActions().waitVisible(saveAndContinueButton, getWaitDuration());
        getActions().click(saveAndContinueButton);
        return new DeliveryDetailsPage();
    }
}
