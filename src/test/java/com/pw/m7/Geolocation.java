package com.pw.m7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.microsoft.playwright.options.AriaRole.*;

@UsePlaywright
public class Geolocation {

    //GPS (mobile), WI-FI data, IP address, etc. (random/blackbox since gmaps does not disclose how it determines location)
    @Test
    void geolocationTest(Playwright pw){
        var browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        var page = browser.newContext(new Browser.NewContextOptions()
                .setLocale("en-GB")
                .setGeolocation(14.348458524044341, 121.04051017804893)
                .setPermissions(List.of("geolocation"))
                .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 12_0 like Mac OS X) " +
                        "AppleWebKit/605.1.15 (KHTML, like Gecko) Version/12.0 Mobile/15E148 Safari/604.1;")
        ).newPage();
        page.navigate("https://maps.google.com");
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Go back to web")).click();
    }
}
