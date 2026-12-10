package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.Config;
import com.automation.pages.*;
import com.automation.utils.ScreenshotUtils;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Automation Exercise")
@Feature("Shopping Cart")
public class AddProductToCartTest extends BaseTest {
    @Test
    @Story("Add two products and verify cart details")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TASK 3 - Add Product To Cart")
    void addTwoProductsAndVerifyCart() {
        ScreenshotUtils screenshots = new ScreenshotUtils();
        HomePage home = new HomePage(page);
        ProductsPage products = new ProductsPage(page);
        ProductsPage.ProductDetails expected;

        Allure.step("Given Open website and navigate to Products page", () -> {
            home.open(Config.baseUrl());
            home.openProducts();
        });

        expected = Allure.step("When add two products to the shopping cart",
            products::addFirstTwoProductsToCart);

        Allure.step("And open shopping cart then verify number of products", () -> {
            home.openCart();
            CartPage cart = new CartPage(page);
            assertEquals(2, cart.rowCount(), "Cart should contain exactly two product rows");
        });

        CartPage cart = new CartPage(page);
        Allure.step("Then Verify first product name, price and quantity", () -> {
            assertEquals(expected.firstName(), cart.productName(0), "First product name should match");
            assertEquals(expected.firstPrice(), cart.price(0), "First product price should match");
            assertEquals("1", cart.quantity(0), "First product quantity should be 1");
        });

        Allure.step("And Verify second product name, price and quantity", () -> {
            assertEquals(expected.secondName(), cart.productName(1), "Second product name should match");
            assertEquals(expected.secondPrice(), cart.price(1), "Second product price should match");
            assertEquals("1", cart.quantity(1), "Second product quantity should be 1");
        });

        Allure.step("And take screenshot", () ->
            screenshots.takeScreenshot(page, "Add Product To Cart"));
}
}
