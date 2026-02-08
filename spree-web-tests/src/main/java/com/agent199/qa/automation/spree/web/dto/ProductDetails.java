package com.agent199.qa.automation.spree.web.dto;

import lombok.Data;

@Data
public class ProductDetails {
    private String name;
    private String regularPrice;
    private String salePrice;
    private String size;
    private String description;
}
