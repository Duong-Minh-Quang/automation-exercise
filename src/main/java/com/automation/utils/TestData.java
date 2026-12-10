package com.automation.utils;

import java.util.UUID;

public final class TestData {
    private TestData() {}

    public static String uniqueEmail() {
        return "qa." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    public static String password() {
        return "Test@12345";
    }
}
