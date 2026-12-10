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
@Feature("User Login")
public class LoginUserTest extends BaseTest {
    @Test
    @Story("Login with a valid account")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TASK 2 - Login User")
    void loginWithCreatedAccount() {
        ScreenshotUtils screenshots = new ScreenshotUtils();
        String username = "QA Login";
        String email = TestData.uniqueEmail();
        String password = TestData.password();
        HomePage home = new HomePage(page);
        AccountPage account = new AccountPage(page);

        Allure.step("Given open website and navigate to registration page", () -> {
            home.open(Config.baseUrl());
            home.clickSignupLogin();
        });

        Allure.step("When create a new account as test precondition", () -> {
            account.register(username, email, password);
            assertTrue(account.accountCreatedVisible(), "Precondition: account should be created");
            account.continueAfterCreation();
        });

        Allure.step("And Logout before performing the login test", home::clickLogout);

        Allure.step("And Login using the newly created valid credentials", () -> {
            home.clickSignupLogin();
            account.login(email, password);
        });

        Allure.step("Then verify login success and displayed username", () -> {
            assertTrue(home.isLoggedInAs(username), "Logged in username should be visible");
            assertTrue(page.url().equals(Config.baseUrl() + "/"),
                "Successful login should return to home page");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Login User"));

        Allure.step("When logout then verify the session has ended", () -> {
            home.clickLogout();
            assertTrue(page.url().contains("/login"), "Logout should return to login page");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Login User"));
}
}
