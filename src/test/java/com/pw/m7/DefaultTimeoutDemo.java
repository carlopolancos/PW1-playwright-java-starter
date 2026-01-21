package com.pw.m7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.SAVINGS_WEB;

@UsePlaywright
public class DefaultTimeoutDemo {

    @Test
    void defaultTimeout(BrowserContext ctx){
        // affects all actions - filling, clicking, selecting, ...  default 30secs
        // does not affect assertions                               default 5secs
        ctx.setDefaultTimeout(10_000);                                //higher-level
        PlaywrightAssertions.setDefaultAssertionTimeout(3000);      //higher-level

        var page = ctx.newPage();
        page.navigate(SAVINGS_WEB);

        var deposit = page.getByTestId("deposit");
        var result = page.getByTestId("result");
        deposit.fill("100", new Locator.FillOptions().setTimeout(1000));    // overrides the higher-level
        assertThat(result).hasText("After 6 Months you will earn $2.00 on your deposit",
                new LocatorAssertions.HasTextOptions().setTimeout(2000));       // overrides the higher-level
    }

    @Test
    void newTest(Browser br){
        var ctx = newContext(br);
    }

    public static BrowserContext newContext(Browser browser){
        var ctx = browser.newContext(new Browser.NewContextOptions());
        ctx.setDefaultTimeout(10_000);
        return ctx;
    }
}
