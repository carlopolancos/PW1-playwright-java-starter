package com.pw.m7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.SAVINGS_WEB;

@UsePlaywright
public class CodingChallenge {

    @Test
    void codingChallenge(Playwright pw){
        var browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        var page = browser.newContext(new Browser.NewContextOptions().setJavaScriptEnabled(false)).newPage();
        page.navigate(SAVINGS_WEB);
        assertThat(page.locator("#warning")).isVisible();
    }
}
