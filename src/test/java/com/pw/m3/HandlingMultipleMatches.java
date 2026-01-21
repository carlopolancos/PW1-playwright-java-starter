package com.pw.m3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.options.AriaRole.*;
import static com.pw.m3.RecommendedLocators.headlessSlow;
import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HandlingMultipleMatches {

    @Test
    void multipleMatchesFails(){
        try (var browser = Playwright.create().chromium().launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            page.getByRole(LINK).click(); //Error: strict mode violation
        }
    }

    @Test
    void multipleMatchesFirstLastNth(){
        try(var browser = Playwright.create().chromium().launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            Locator buttons = page.getByRole(BUTTON);

            System.out.println(buttons.first().textContent());
            System.out.println(buttons.last().textContent());
            System.out.println(buttons.nth(1).textContent());
        }
    }

    @Test
    void multipleMatchesCountOrIterate(){
        try(var browser = Playwright.create().chromium().launch(headlessSlow())) {
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Register")).click();

            var warnings = page.locator(".invalid-feedback");
            assertEquals(warnings.count(), 3);

            for(var message : warnings.all()){
                assertTrue(message.isVisible());
            }
        }
    }
}
