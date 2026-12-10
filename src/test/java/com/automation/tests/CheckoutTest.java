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
@Feature("Checkout")
public class CheckoutTest extends BaseTest {
    @Test
    @Story("Login, checkout and place an order")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("TASK 4 - Checkout Flow")
    void checkoutAndPlaceOrder() {
        ScreenshotUtils screenshots = new ScreenshotUtils();
        String username = "QA Checkout";
        String email = TestData.uniqueEmail();
        String password = TestData.password();
        HomePage home = new HomePage(page);
        AccountPage account = new AccountPage(page);

        Allure.step("Given Open website and navigate to Signup / Login", () -> {
            home.open(Config.baseUrl());
            home.clickSignupLogin();
        });

        Allure.step("When Register a fresh account then verify account creation", () -> {
            account.register(username, email, password);
            assertTrue(account.accountCreatedVisible(), "Precondition: account should be created");
            account.continueAfterCreation();
            assertTrue(home.isLoggedInAs(username), "Registered user should be logged in");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Checkout"));

        Allure.step("When add a product to cart", () -> {
            home.openProducts();
            new ProductsPage(page).addFirstProductToCart();
        });

        Allure.step("And open cart then verify selected product is present", () -> {
            home.openCart();
            assertEquals(1, new CartPage(page).rowCount(), "Cart should contain one product");
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Checkout"));

        Allure.step("When proceed to checkout", () -> new CartPage(page).proceedToCheckout());

        CheckoutPage checkout = new CheckoutPage(page);
        Allure.step("Then verify delivery address details", () ->
            assertTrue(checkout.deliveryAddressContainsExpectedData(),
                "Delivery address should match the registered account information"));
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Checkout"));

        Allure.step("When enter payment details and place the order", () ->
            checkout.placeOrder("QA Automation", "4111111111111111", "123", "12", "2030"));

        Allure.step("Then verify order placed confirmation", () -> {
            String confirmation = checkout.orderConfirmation();
            Allure.addAttachment("Order confirmation page", "text/plain", confirmation);

            boolean orderConfirmed =
                confirmation.contains("Your order has been placed successfully!")
                || confirmation.contains("Congratulations! Your order has been confirmed!")
                || confirmation.contains("Order Placed");

            assertTrue(orderConfirmed,
                "Order confirmation message should be visible. Actual page text: " + confirmation);
        });
        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Checkout"));
}
}
