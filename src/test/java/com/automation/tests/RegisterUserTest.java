package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.Config;
import com.automation.pages.*;
import com.automation.utils.ScreenshotUtils;
import com.automation.utils.TestData;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Automation Exercise")
@Feature("User Registration")
public class RegisterUserTest extends BaseTest {
    @Test
    @Story("Register a new user and logout")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TASK 1 - Register User")
    void registerUserAndLogout() {
        ScreenshotUtils screenshots = new ScreenshotUtils();
        String name = "QA Register";
        String email = TestData.uniqueEmail();
        HomePage home = new HomePage(page);
        AccountPage account = new AccountPage(page);

        Allure.step("Given open Automation Exercise home page", () -> {
            home.open(Config.baseUrl());
            assertTrue(page.url().startsWith(Config.baseUrl()), "Home page URL should be correct");
        });

        Allure.step("When navigate to Signup / Login page", () -> {
            home.clickSignupLogin();
            assertTrue(page.url().contains("/login"), "Should navigate to login/register page");
        });

        Allure.step("And Fill registration form and create a new account", () ->
            account.register(name, email, TestData.password()));

        Allure.step("Then Verify account creation confirmation", () ->
            assertTrue(account.accountCreatedVisible(), "Account Created confirmation should be visible"));
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Register User"));

        Allure.step("When Continue then verify the registered username", () -> {
            account.continueAfterCreation();
            assertTrue(home.isLoggedInAs(name), "Newly registered username should be displayed");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Register User"));

        Allure.step("When Logout then verify user is redirected to login page", () -> {
            home.clickLogout();
            assertTrue(page.url().contains("/login"), "User should be logged out and returned to login page");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Register User"));
}
}
