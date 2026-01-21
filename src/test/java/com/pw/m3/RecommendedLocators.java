package com.pw.m3;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.HOME_WEB;

public class RecommendedLocators {

    @Test
    void recommendedLocators(){
        try(var browser = Playwright.create().chromium()
                .launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            Locator name = page.getByLabel("First name");
            name.fill("Sofia");
            name.clear();

            page.getByLabel("First name").fill("Andrejs");

            page.getByRole(BUTTON, name("Register")).click();

            var warning = page.getByText("Valid last name is required");
//            Assertions.assertTrue(warning.isVisible());
            assertThat(warning).isVisible();
        }
    }

    public static BrowserType.LaunchOptions headlessSlow(){
        return new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000);
    }

    public static Page.GetByRoleOptions name(String name) {
        return new Page.GetByRoleOptions().setName(name).setExact(true);
    }
}
