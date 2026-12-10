package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage extends BasePage {
    public CartPage(Page page) { super(page); }

    public int rowCount() { return page.locator("#cart_info_table tbody tr").count(); }
    public String productName(int index) {
        return page.locator("#cart_info_table tbody tr").nth(index).locator(".cart_description h4 a").innerText().trim();
    }
    public String price(int index) {
        return page.locator("#cart_info_table tbody tr").nth(index).locator(".cart_price p").innerText().trim();
    }
    public String quantity(int index) {
        return page.locator("#cart_info_table tbody tr").nth(index).locator(".cart_quantity button").innerText().trim();
    }
    public void proceedToCheckout() {
        page.locator(".check_out").first().click();
    }
    public void proceedToRegisterOrLogin() {
        page.locator("#checkoutModal a[href='/login']").click();
    }
}
