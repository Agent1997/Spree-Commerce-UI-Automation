package com.agent199.qa.automation.platform.core.testng;

import com.agent199.qa.automation.platform.core.ui.UIAutomationManager;
import org.testng.*;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class AutomationListener implements ISuiteListener, IRetryAnalyzer, IAnnotationTransformer {

    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult iTestResult) {
        int maxRetryCount = 2;
        if (retryCount < maxRetryCount) {
            retryCount++;
            UIAutomationManager.reset();
            return true;
        }
        return false;
    }

    @Override
    public void transform(ITestAnnotation annotation, Class testClass,
                          Constructor testConstructor, Method testMethod) {
        if (annotation.getRetryAnalyzerClass() == null ||
                annotation.getRetryAnalyzerClass().getName().contains("DisabledRetryAnalyzer")) {
            annotation.setRetryAnalyzer(AutomationListener.class);
        }
    }

    @Override
    public void onStart(ISuite suite) {
        UIAutomationManager.init();
    }

    @Override
    public void onFinish(ISuite suite) {
        UIAutomationManager.quit();
    }
}
