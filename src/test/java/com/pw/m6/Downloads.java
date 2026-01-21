package com.pw.m6;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.SAVINGS_WEB;

@UsePlaywright
public class Downloads {

    @Test // To download ZIPs or other files that can't be previewed -> can use W/ HEAD or HEADLESS
    void authDemoCreate(Playwright pw){
        var page = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000)).newPage();
        page.navigate(SAVINGS_WEB);
        Download download = page.waitForDownload(() -> {
           page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Download Our Offer")).click();
        });

        System.out.println(download.path());
        System.out.println(download.suggestedFilename());
    }

    @Test // To download PDFs or other files that can be previewed -> only use HEADLESS (default)
    void authDemoCreate0(Playwright pw){
        var page = pw.chromium().launch(new BrowserType.LaunchOptions().setSlowMo(1000)).newPage();
        page.navigate(SAVINGS_WEB);
        Download download = page.waitForDownload(() -> {
            page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Download Our Offer")).click();
        });

        System.out.println(download.path());
        System.out.println(download.suggestedFilename());
    }

}
