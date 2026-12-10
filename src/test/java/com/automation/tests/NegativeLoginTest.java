package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.Config;
import com.automation.pages.AccountPage;
import com.automation.pages.HomePage;
import com.automation.utils.TestData;
import com.automation.utils.ScreenshotUtils;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Automation Exercise")
@Feature("Negative Login")
public class NegativeLoginTest extends BaseTest {
    @Test
    @Story("Reject login with an incorrect password")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TASK 5 - Negative Login")
    void loginWithWrongPassword() {
        ScreenshotUtils screenshots = new ScreenshotUtils();
        HomePage home = new HomePage(page);
        AccountPage account = new AccountPage(page);

        Allure.step("Given open website and navigate to login page", () -> {
            home.open(Config.baseUrl());
            home.clickSignupLogin();
            assertTrue(page.url().contains("/login"), "Login page should be displayed");
        });

        Allure.step("When submit login form with an invalid email and password", () ->
            account.login(TestData.uniqueEmail(), "WrongPassword!123"));

        Allure.step("Then verify the application displays the invalid credentials message", () -> {
            String error = account.loginError();
            assertTrue(error.toLowerCase().contains("incorrect"),
                "Error message should indicate incorrect email/password");
            assertTrue(page.url().contains("/login"), "User should remain on login page");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Negative Login"));
}
}
