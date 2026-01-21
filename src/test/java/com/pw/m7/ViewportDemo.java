package com.pw.m7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.ViewportSize;
import org.junit.jupiter.api.Test;

import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class ViewportDemo {

    @Test
    void viewportSizeDemo(Playwright pw) throws InterruptedException {
        var browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        var ctx = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(500, 500)
                // or
                .setViewportSize(new ViewportSize(500,500))
                // or
                .setViewportSize(ViewportSizes.IPHONE_X)
                .setUserAgent(null)
                .setDeviceScaleFactor(3)
                .setIsMobile(true)
                .setHasTouch(true)
        );

        var ctx2 = browser.newContext(Devices.iphoneX());               // using class, better
        var ctx3 = browser.newContext(DevicesEnum.IPHONE_X.get());      // using enum

        var page = ctx.newPage();
        page.navigate(HOME_WEB);
        Thread.sleep(2000);
    }

    public static class ViewportSizes{
        public static final ViewportSize IPHONE_X = new ViewportSize(375, 812);
        public static final ViewportSize GALAXY_S5 = new ViewportSize(360, 640);

    }

    static class Devices {
        private static Browser.NewContextOptions base(){
            return new Browser.NewContextOptions().setIsMobile(true).setHasTouch(true);
        }

        static Browser.NewContextOptions iphoneX(){
            return base()
                    .setViewportSize(375, 812)
                    .setUserAgent(null)
                    .setDeviceScaleFactor(3);
        }
    }

    public enum DevicesEnum {
        IPHONE_X(375, 812, null);

        private final int width;
        private final int height;
        private final String userAgent;

        DevicesEnum(int width, int height, String userAgent){
            this.width = width;
            this.height = height;
            this.userAgent = userAgent;
        }

        private Browser.NewContextOptions base(){
            return new Browser.NewContextOptions()
                    .setIsMobile(true)
                    .setHasTouch(true);
        }

        private Browser.NewContextOptions get(){
            return base()
                    .setViewportSize(width, height)
                    .setUserAgent(userAgent);
        }
    }
}
