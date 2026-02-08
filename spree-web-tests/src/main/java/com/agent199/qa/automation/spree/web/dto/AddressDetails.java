package com.agent199.qa.automation.spree.web.dto;

import lombok.Data;

@Data
public class AddressDetails {
    private String country;
    private String streetAndHouseNumber;
    private String city;
    private String postalCode;
}
