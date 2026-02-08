package com.agent199.qa.automation.spree.web.navigation;

import com.agent199.qa.automation.platform.core.config.Configs;
import com.agent199.qa.automation.platform.core.enums.TestEnvironments;

public class BaseUrl {

    public static String get(){
        TestEnvironments env = Configs.getConfig().getTestEnvironment();
        if(env == TestEnvironments.UAT){
            return "https://demo.spreecommerce.org";
        }else {
            throw new RuntimeException(String.format("Environment %s not configured", env));
        }
    }
}
