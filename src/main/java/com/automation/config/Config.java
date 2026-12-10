package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) PROPERTIES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Config() {}

    public static String get(String key, String defaultValue) {
        return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue));
    }

    public static String baseUrl() { return get("base.url", "https://automationexercise.com"); }
    public static boolean headless() { return Boolean.parseBoolean(get("headless", "true")); }
    public static int timeout() { return Integer.parseInt(get("timeout.ms", "15000")); }
}
