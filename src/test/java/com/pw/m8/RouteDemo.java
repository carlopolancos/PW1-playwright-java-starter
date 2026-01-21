package com.pw.m8;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.SAVINGS_WEB;

@UsePlaywright
public class RouteDemo {

    @Test
    void routeFulfill(Page page){
        page.route("**/*.pdf", route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(404)
                .setContentType("text/plain")
                .setBody("Not Found!")
        ));

        page.navigate(SAVINGS_WEB);
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Download Our Offer")).click();

        page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("screenshots/replaced.png")));

        page.waitForURL("**/*.pdf");

        var body = page.locator("body");
        assertThat(body).hasText("Not Found!");
    }
}
