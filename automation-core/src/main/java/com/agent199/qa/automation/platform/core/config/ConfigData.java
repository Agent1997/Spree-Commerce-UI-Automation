package com.agent199.qa.automation.platform.core.config;

import com.agent199.qa.automation.platform.core.enums.BrowserName;
import com.agent199.qa.automation.platform.core.enums.EngineType;
import com.agent199.qa.automation.platform.core.enums.ExecutionMode;
import com.agent199.qa.automation.platform.core.enums.TestEnvironments;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Value
@Builder(toBuilder = true)
@ToString
public class ConfigData {
    @Getter(AccessLevel.NONE)
    String testEnvironment;

    @Getter(AccessLevel.NONE)
    String executionMode;

    @Getter(AccessLevel.NONE)
    String browser;

    @Getter(AccessLevel.NONE)
    String engine;

    @Getter(AccessLevel.NONE)
    String navigationTimeout;

    @Getter(AccessLevel.NONE)
    String defaultTimeout;

    @JsonCreator
    public ConfigData(
            @JsonProperty(CLIConfigKeys.TEST_ENVIRONMENT) String testEnvironment,
            @JsonProperty(CLIConfigKeys.EXECUTION_MODE) String executionMode,
            @JsonProperty(CLIConfigKeys.BROWSER) String browser,
            @JsonProperty(CLIConfigKeys.ENGINE) String engine,
            @JsonProperty(CLIConfigKeys.NAVIGATION_TIMEOUT) String navigationTimeout,
            @JsonProperty(CLIConfigKeys.DEFAULT_TIMEOUT) String defaultTimeout) {
        this.testEnvironment = testEnvironment;
        this.executionMode = executionMode;
        this.browser = browser;
        this.engine = engine;
        this.navigationTimeout = navigationTimeout;
        this.defaultTimeout = defaultTimeout;
    }

    public TestEnvironments getTestEnvironment(){
        return TestEnvironments.fromString(testEnvironment);
    }

    public ExecutionMode getExecutionMode(){
        return ExecutionMode.fromString(this.executionMode);
    }

    public BrowserName getBrowser(){
        return BrowserName.fromString(this.browser);
    }

    public EngineType getEngine(){
        return EngineType.fromString(this.engine);
    }

    public Integer getNavigationTimeout(){
        return Integer.valueOf(navigationTimeout);
    }

    public Integer getDefaultTimeout(){
        return Integer.valueOf(defaultTimeout);
    }
}
