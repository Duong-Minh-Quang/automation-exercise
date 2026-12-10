package com.automation.pages;

import com.automation.config.Config;
import com.microsoft.playwright.Page;

public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
        this.page.setDefaultTimeout(Config.timeout());
    }

    public String currentUrl() { return page.url(); }
}
