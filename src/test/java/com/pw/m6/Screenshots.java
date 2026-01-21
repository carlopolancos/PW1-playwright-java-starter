package com.pw.m6;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.HOME_WEB;

public class Screenshots extends TestScriptBase {

    @Test
    void screenshots(){
        page.navigate(HOME_WEB);
        var nameInput = page.getByLabel("First name");
        nameInput.fill("Master");
        page.getByRole(BUTTON, name("Register").setExact(true)).click();

        //basic
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("screenshots/capture.jpg")));

        //advanced
        var elementsToMask = page.locator(".form-control").all();
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/capture-advanced.jpg"))
                .setFullPage(true)
                .setMask(elementsToMask)
                .setMaskColor("blue"));

        var feedback = page.locator(".invalid-feedback").all();
        for (var msg : feedback){
            assertThat(msg).not().isVisible();
        }
    }
}
