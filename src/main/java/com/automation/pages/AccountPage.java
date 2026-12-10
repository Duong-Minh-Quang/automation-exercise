package com.automation.pages;

import com.automation.constants.TestConstants;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AccountPage extends BasePage {
    public AccountPage(Page page) { super(page); }

    public void register(String name, String email, String password) {
        page.locator("[data-qa='signup-name']").fill(name);
        page.locator("[data-qa='signup-email']").fill(email);
        page.locator("[data-qa='signup-button']").click();

        page.locator("#id_gender1").check();
        page.locator("[data-qa='password']").fill(password);
        page.locator("[data-qa='days']").selectOption("10");
        page.locator("[data-qa='months']").selectOption("5");
        page.locator("[data-qa='years']").selectOption("1995");
        page.locator("[data-qa='first_name']").fill(TestConstants.FIRST_NAME);
        page.locator("[data-qa='last_name']").fill(TestConstants.LAST_NAME);
        page.locator("[data-qa='company']").fill(TestConstants.COMPANY);
        page.locator("[data-qa='address']").fill(TestConstants.ADDRESS);
        page.locator("[data-qa='country']").selectOption(TestConstants.COUNTRY);
        page.locator("[data-qa='state']").fill(TestConstants.STATE);
        page.locator("[data-qa='city']").fill(TestConstants.CITY);
        page.locator("[data-qa='zipcode']").fill(TestConstants.ZIP);
        page.locator("[data-qa='mobile_number']").fill(TestConstants.MOBILE);
        page.locator("[data-qa='create-account']").click();
    }

    public boolean accountCreatedVisible() {
        return page.locator("h2[data-qa='account-created']").isVisible();
    }

    public void continueAfterCreation() {
        page.locator("[data-qa='continue-button']").click();
    }

    public void login(String email, String password) {
        page.locator("[data-qa='login-email']").fill(email);
        page.locator("[data-qa='login-password']").fill(password);
        page.locator("[data-qa='login-button']").click();
    }

    public String loginError() {
        Locator error = page.locator("form").filter(
            new Locator.FilterOptions().setHas(page.locator("[data-qa='login-button']"))
        ).locator("p");
        return error.first().innerText();
    }
}
