package com.pw.m3;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;

import static org.example.Constants.HOME_WEB;

public class SlowingThingsDown {

    @Test
    void firstPlaywrightScriptRefactoredNew() {
        try (var browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000))){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);
            System.out.println(page.title());
        }
    }
}
