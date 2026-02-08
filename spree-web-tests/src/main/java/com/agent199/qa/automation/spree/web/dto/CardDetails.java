package com.agent199.qa.automation.spree.web.dto;

import lombok.Data;

@Data
public class CardDetails {
    private String cardNumber;
    private String expiryDate;
    private String cvv;
}
