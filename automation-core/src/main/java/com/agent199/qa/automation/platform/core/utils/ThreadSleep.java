package com.agent199.qa.automation.platform.core.utils;

import java.time.Duration;

public class ThreadSleep {

    public static void sleep(Duration duration){
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
