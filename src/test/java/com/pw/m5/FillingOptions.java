package com.pw.m5;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.junit.UsePlaywright;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.options.AriaRole.BUTTON;
import static org.example.Constants.HOME_WEB;


@UsePlaywright
public class FillingOptions extends TestScriptBase {

    @Test
    void fillingTest(Page page){
        page.navigate(HOME_WEB);

        page.getByLabel("First name").fill("Carlo");
        page.getByLabel("Date of birth").fill("2024-10-28");
    }

    @Test
    void forcingTest(Playwright pw){
        var page = pw.chromium().launch(headlessSlow()).newPage();
        page.navigate(HOME_WEB);

        var button = page.getByRole(BUTTON, name("Register"));
        var textarea = page.locator("#textarea");

        button.click();
        textarea.fill("test", new Locator.FillOptions().setForce(true));
    }
}
