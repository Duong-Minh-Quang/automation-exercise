package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductsPage extends BasePage {
    public ProductsPage(Page page) { super(page); }

    public ProductDetails addFirstTwoProductsToCart() {
        page.locator(".productinfo").first().waitFor();
        Locator firstCard = page.locator(".productinfo").nth(0);
        Locator secondCard = page.locator(".productinfo").nth(1);

        String firstName = firstCard.locator("p").innerText().trim();
        String firstPrice = firstCard.locator("h2").innerText().trim();
        String secondName = secondCard.locator("p").innerText().trim();
        String secondPrice = secondCard.locator("h2").innerText().trim();

        firstCard.locator("a.add-to-cart").click();
        page.locator("#cartModal").locator("a[href='/view_cart']").click();

        page.goBack();
        secondCard = page.locator(".productinfo").nth(1);
        secondCard.locator("a.add-to-cart").click();
        page.locator("#cartModal").locator("button.close-modal").click();

        return new ProductDetails(firstName, firstPrice, secondName, secondPrice);
    }

    public ProductDetails addFirstProductToCart() {
        page.locator(".productinfo").first().waitFor();
        Locator card = page.locator(".productinfo").first();
        String name = card.locator("p").innerText().trim();
        String price = card.locator("h2").innerText().trim();
        card.locator("a.add-to-cart").click();
        page.locator("#cartModal").locator("button.close-modal").click();
        return new ProductDetails(name, price, null, null);
    }

    public record ProductDetails(String firstName, String firstPrice, String secondName, String secondPrice) {}
}
