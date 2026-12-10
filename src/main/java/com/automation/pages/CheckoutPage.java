package com.automation.pages;

import com.automation.constants.TestConstants;
import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {
    public CheckoutPage(Page page) { super(page); }

    public boolean deliveryAddressContainsExpectedData() {
        String address = page.locator("#address_delivery").innerText();
        return address.contains(TestConstants.FIRST_NAME)
            && address.contains(TestConstants.LAST_NAME)
            && address.contains(TestConstants.ADDRESS)
            && address.contains(TestConstants.CITY)
            && address.contains(TestConstants.ZIP);
    }

    public void placeOrder(String nameOnCard, String cardNumber, String cvc, String month, String year) {
        page.locator("a[href='/payment']").click();
        page.locator("[data-qa='name-on-card']").fill(nameOnCard);
        page.locator("[data-qa='card-number']").fill(cardNumber);
        page.locator("[data-qa='cvc']").fill(cvc);
        page.locator("[data-qa='expiry-month']").fill(month);
        page.locator("[data-qa='expiry-year']").fill(year);
        page.locator("[data-qa='pay-button']").click();
    }

    public String orderConfirmation() {
        // Read the full confirmation page because the success message may not
        // be inside the [data-qa='order-placed'] heading on every page version.
        return page.locator("body").innerText();
    }
}
