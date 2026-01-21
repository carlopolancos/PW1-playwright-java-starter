package com.pw.m8;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.SAVINGS_WEB;

@UsePlaywright
public class RouteAbort {

    @Test
    void routeAbort(Page page, Browser browser)
     {
//        browser.newContext(new Browser.NewContextOptions().setJavaScriptEnabled(false));    disable all JS including embedded
                                                                                            //does does not block traffic
 //        page.route("**/*.{png, jpg, jpeg}", route -> route.abort());
        page.route("**/*.js", route -> route.abort());              //disables all JS traffic, does not black embeddded
        page.navigate(SAVINGS_WEB);
        page.getByTestId("deposit").fill("10");
        assertThat(page.locator("#result")).not().isVisible();
    }
}
