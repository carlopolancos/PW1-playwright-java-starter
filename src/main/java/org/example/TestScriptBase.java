package org.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.*;

public class TestScriptBase {

    static Playwright pw;
    static Browser browser;
    protected Page page;

    @BeforeAll
    static void setup(){
        pw = Playwright.create();
        browser = pw.chromium().launch(headlessSlow());
    }

    @BeforeEach
    void setupPage(){
//        page = browser.newContext(getConfig("en-GB")).newPage();
        page = browser.newPage();
    }

    protected static Browser.NewContextOptions getConfig(String locale) {
        return new Browser.NewContextOptions().setLocale(locale);
    }

    @AfterEach
    void cleanupPage(){
        page.close();
    }

    @AfterAll
    static void cleanup(){
        if(pw!=null){
            pw.close();
        }
    }

    protected static BrowserType.LaunchOptions headlessSlow() {
        return new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000);
    }

    protected static Page.GetByRoleOptions name(String name) {
        return new Page.GetByRoleOptions().setName(name).setExact(true);
    }
}
