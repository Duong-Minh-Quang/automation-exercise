package com.automation.utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;

/**
 * Reusable utility for capturing and attaching screenshots to Allure.
 * Create one instance per test case so screenshot numbering starts at SS01
 * and increments independently for that test case.
 */
public class ScreenshotUtils {
    private int screenshotCounter = 0;

    public void takeScreenshot(Page page, String testCaseName) {
        if (page == null) {
            throw new IllegalArgumentException("Page must not be null.");
        }
        if (testCaseName == null || testCaseName.isBlank()) {
            throw new IllegalArgumentException("Test case name must not be blank.");
        }

        screenshotCounter++;
        String attachmentName = String.format("%s_SS%02d", testCaseName, screenshotCounter);

        byte[] screenshot = page.screenshot(
            new Page.ScreenshotOptions().setFullPage(true)
        );

        Allure.addAttachment(
            attachmentName,
            "image/png",
            new ByteArrayInputStream(screenshot),
            ".png"
        );
    }
}
