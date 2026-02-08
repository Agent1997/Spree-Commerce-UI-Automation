package com.agent199.qa.automation.spree.web.dto;

import lombok.Data;

@Data
public class ShippingAddressDetails {
    private AddressDetails addressDetails;
    private CustomerDetails customerDetails;
}
