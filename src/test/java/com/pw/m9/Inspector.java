package com.pw.m9;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;

@UsePlaywright
public class Inspector {

    @Test
    void traceViewerFailingTestDemo(Playwright pw){
        var browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newContext().newPage();
        page.navigate("https://playwright.dev/java/");

//        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Search (Ctrl+K)")).click();
//        page.getByRole(SEARCHBOX, new Page.GetByRoleOptions().setName("Search")).fill("codegen");
//        page.getByRole(LINK, new Page.GetByRoleOptions().setName("Running Codegen Generating")).click();
//        assertThat(page.getByRole(HEADING, new Page.GetByRoleOptions().setName("Running CodegenDirect link to"))).isVisible();
        page.pause();
        //or
        // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://playwright.dev/"
        // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="--help"
        // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="help codegen"
        // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen --viewport-size=800,600 https://playwright.dev/"

    }
}
