
package com.revolt.vps.config;

import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public final class VpsAutomationConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = VpsAutomationConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }

            PROPERTIES.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private VpsAutomationConfig() {
    }

    public static String get(String key) {
        String value = getConfiguredValue(key);

        if (value == null || value.isBlank()) {
            throw new RuntimeException("Missing config key: " + key);
        }

        return value.trim();
    }

    public static String getOrDefault(String key, String defaultValue) {
        String value = getConfiguredValue(key);
        return (value == null || value.isBlank()) ? defaultValue : value.trim();
    }

    private static String getConfiguredValue(String key) {
        String envKey = "VPS_" + key.replace('.', '_').toUpperCase(Locale.ROOT);

        return System.getProperty(key,
                System.getenv().getOrDefault(envKey, PROPERTIES.getProperty(key)));
    }

    public static int getInt(String key, int defaultValue) {
        return Integer.parseInt(getOrDefault(key, String.valueOf(defaultValue)));
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        return Boolean.parseBoolean(getOrDefault(key, String.valueOf(defaultValue)));
    }
}
