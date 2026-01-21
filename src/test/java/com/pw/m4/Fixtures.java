package com.pw.m4;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertEquals;

@UsePlaywright
public class Fixtures {

    @Test
    void testWithPageFixture(Page page){
        page.navigate(HOME_WEB);
        assertEquals("Credit Association", page.title());
    }

    @Test
    void testWithBrowserFixture(Browser browser){
        var context = browser.newContext(new Browser.NewContextOptions().setLocale("en-GB").setBaseURL(HOME_WEB));
        var page = context.newPage();
        page.navigate(HOME_WEB);
    }
}
