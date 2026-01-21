package com.pw.m9;

import com.microsoft.playwright.*;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;

@UsePlaywright
public class TraceViewer {

    Playwright pw;
    Browser br;
    BrowserContext context;

    @Test
    void traceViewerDemo(){
        pw = Playwright.create();
        br = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

        context = br.newContext();

        //Start capturing
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
        );

        Page page = context.newPage();
        page.navigate("https://playwright.dev/java/");
        page.locator("a[class='getStarted_Sjon']").click();
        page.locator("a[href='/java/docs/trace-viewer']").click();

        var title = page.getByRole(HEADING, name("Trace viewerr").setExact(true));
        assertThat(title).isVisible();
    }

    private static Page.GetByRoleOptions name(String name) {
        return new Page.GetByRoleOptions().setName(name);
    }

    @AfterEach
    void cleanup(){
        //Finish capturing
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip"))
        );

        pw.close();
    }

    // mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace trace.zip"
    // NOTES:
    // on root folder, check trace file name
}
