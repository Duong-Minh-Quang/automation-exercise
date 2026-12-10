package com.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class HomePage extends BasePage {
    public HomePage(Page page) { super(page); }

    public void open(String baseUrl) { page.navigate(baseUrl); }
    public void clickSignupLogin() { page.locator("a[href='/login']").click(); }
    public void clickLogout() { page.locator("a[href='/logout']").click(); }
    public boolean isLoggedInAs(String username) {
        Locator loggedIn = page.locator("a:has-text('Logged in as')");
        return loggedIn.count() > 0 && loggedIn.innerText().contains(username);
    }
    public void openProducts() { page.locator("a[href='/products']").first().click(); }
    public void openCart() { page.locator("a[href='/view_cart']").first().click(); }
}
