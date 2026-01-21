package com.pw.m3;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.pw.m3.RecommendedLocators.headlessSlow;
import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GenericLocators {

    @Test
    void cssAndXpathDemo(){
        try (var browser = Playwright.create().chromium().launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            page.locator(".needs-validation label[for='firstName']").fill("Master");
            page.locator("//form//button[2]").click();

            assertTrue(page.getByText("Valid last name is required").isVisible());
        }
    }
}
