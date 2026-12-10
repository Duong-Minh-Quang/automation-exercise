package com.automation.base;

import com.automation.config.Config;
import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;

import java.io.ByteArrayInputStream;

@ExtendWith(BaseTest.FailureScreenshotExtension.class)
public abstract class BaseTest {
    protected static Page currentPage;
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeEach
    void setUp() {
        playwright = Playwright.create();
        String browserName = Config.get("browser", "chromium");
        BrowserType type = browserName.equalsIgnoreCase("firefox")
            ? playwright.firefox()
            : browserName.equalsIgnoreCase("webkit") ? playwright.webkit() : playwright.chromium();
        browser = type.launch(new BrowserType.LaunchOptions().setHeadless(Config.headless()));
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1440, 900));
        page = context.newPage();
        page.setDefaultTimeout(Config.timeout());
        currentPage = page;
    }

    @AfterEach
    void tearDown() {
        currentPage = null;
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    public static class FailureScreenshotExtension implements AfterTestExecutionCallback {
        @Override
        public void afterTestExecution(ExtensionContext context) {
            if (context.getExecutionException().isPresent() && currentPage != null) {
                try {
                    byte[] screenshot = currentPage.screenshot(
                        new Page.ScreenshotOptions().setFullPage(true));
                    Allure.addAttachment("Failure screenshot", "image/png",
                        new ByteArrayInputStream(screenshot), ".png");
                } catch (Exception ignored) {
                    // Preserve the original test failure if screenshot capture is unavailable.
                }
            }
        }
    }
}
