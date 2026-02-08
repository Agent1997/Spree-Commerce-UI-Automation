package com.agent199.qa.automation.platform.core.ui;

public interface UIAutomation extends AutoCloseable{
    Actions actions();
    Assertions assertions();
    UIAutomation frame(Locator iframeLocator);
    void resetContext();
    @Override
    void close();
}
