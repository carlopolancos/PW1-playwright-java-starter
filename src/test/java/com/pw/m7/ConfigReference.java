package com.pw.m7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

import java.net.URI;
import java.nio.file.Path;
import java.util.Map;

public class ConfigReference {

    public static void main (String[] args){
        var pw = Playwright.create(new Playwright.CreateOptions().setEnv(Map.of("key1", "val1"))); // normal env variables
        var chromium = pw.chromium();
        var browser = chromium.launch(new BrowserType.LaunchOptions()
                .setHeadless(false) // default is true
                .setSlowMo(1_000) // slow down each action to be performed (per line)
                .setTimeout(10_000) //max time for browser instance to start (default is 30secs)
                .setDownloadsPath(Path.of(URI.create("C:/Users/carlo.polancos/Downloads"))) // paths saved are also cleaned up after test or browser.onclose();
                .setChannel("chrome")
        );

        var ctx = browser.newContext(new Browser.NewContextOptions()
                .setStorageState(null) // for auth (loading context)
                .setHttpCredentials(null) // basic auth: username & pwd
                .setExtraHTTPHeaders(null)
                .setJavaScriptEnabled(false)
                .setBaseURL("...")
                .setLocale("de-DE")
                .setGeolocation(null)
                .setViewportSize(null)
//                .cookies
//                .setTimeout
        );

        ctx.addCookies(null);
        ctx.setDefaultNavigationTimeout(2000);
        ctx.setDefaultTimeout(3000); // max time for all methods accepting "timeout" default is 30secs for actions, 5secs for assertions
    }
}
