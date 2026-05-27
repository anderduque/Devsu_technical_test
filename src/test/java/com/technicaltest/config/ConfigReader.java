package com.technicaltest.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config/test.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("No se encontro el archivo config/test.properties");
            }
            PROPERTIES.load(inputStream);
        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String environmentValue = System.getenv(toEnvironmentKey(key));
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        return PROPERTIES.getProperty(key);
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static Duration getDurationSeconds(String key) {
        return Duration.ofSeconds(Long.parseLong(get(key)));
    }

    private static String toEnvironmentKey(String key) {
        return key.toUpperCase().replace(".", "_").replace("-", "_");
    }
}
