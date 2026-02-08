package com.agent199.qa.automation.platform.core.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.function.Consumer;

@Slf4j
public class Configs {
    private static final String CONFIG_DIR_NAME = ".testAutoConfigs";
    private static final String CONFIG_FILE_NAME = "config.json";

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static volatile ConfigData config;

    public static ConfigData getConfig() {
        if (config == null) {
            synchronized (Configs.class) {
                if (config == null) {
                    log.info("Loading configs");
                    config = loadConfigsFromFile();
                    config = applyCliOverrides(config);
                }
            }
        }
        return config;
    }

    private static ConfigData loadConfigsFromFile() {
        Path configFile = resolveConfigFile();
        if (configFile == null){
            return ConfigData.builder().build();
        }
        try {
            return MAPPER.readValue(Files.newBufferedReader(configFile), ConfigData.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + configFile, e);
        }
    }

    private static Path resolveConfigFile() {
        Path current = Paths.get(System.getProperty("user.dir"));
        while (current != null) {
            Path configDir = current.resolve(CONFIG_DIR_NAME);
            Path configFile = configDir.resolve(CONFIG_FILE_NAME);
            if (Files.exists(configFile)) {
                return configFile;
            }
            current = current.getParent();
            log.info("Current path: {}", current);
        }
        log.warn("Config file not found");
        return null;
    }

    private static ConfigData applyCliOverrides(ConfigData config) {
        ConfigData.ConfigDataBuilder builder = config.toBuilder();
        Map<String, Consumer<String>> cliOverrides = Map.ofEntries(
                Map.entry(CLIConfigKeys.TEST_ENVIRONMENT, builder::testEnvironment)
        );

        cliOverrides.forEach((key, setter) -> {
            String fromProperty = System.getProperty(key);
            String fromEnv = System.getenv(key);
            String value = (fromProperty != null) ? fromProperty : fromEnv;

            if (value != null && !value.isBlank()) {
                log.info("Overriding '{}' config from CLI or environment.", key);
                setter.accept(value.trim());
            }
        });

        return builder.build();
    }
}
