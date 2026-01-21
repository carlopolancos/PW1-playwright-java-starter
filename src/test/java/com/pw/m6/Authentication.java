package com.pw.m6;

import com.microsoft.playwright.*;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;

@UsePlaywright
public class Authentication {

    @Test
    void authDemoCreate(Playwright pw){
        var ctx = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000)).newContext();
        var page = ctx.newPage();
        page.navigate("https://github.com/login");
        page.locator("#login_field").fill("carlo.polancos@awsys-i.com");
        page.locator("#password").fill("BabySiey100525!!");
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Sign in").setExact(true)).click();

        assertThat(page.getByLabel("Open user navigation menu")).isVisible();

        ctx.storageState(new BrowserContext.StorageStateOptions()
                .setPath(Paths.get("state.json"))); // save context
    }

    @Test
    void authDemoUse(Browser browser){
        var ctx = browser.newContext(new Browser.NewContextOptions()
                .setStorageStatePath(Paths.get("state.json"))); // load context
        var page = ctx.newPage();
        page.navigate("https://github.com");

        assertThat(page.getByLabel("Open user navigation menu")).isVisible();

    }
}
