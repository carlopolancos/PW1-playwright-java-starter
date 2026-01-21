package com.pw.m5;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class ClickingOptions extends TestScriptBase {

    @Test
    void clickingTest(Page page){
        page.navigate(HOME_WEB);
        var button = page.getByRole(BUTTON, name("Register"));

        button.click();
        button.click();
        button.click();

        for(int i = 0; i < 5; i++){
            button.click();
        }

        button.click(new Locator.ClickOptions().setClickCount(5));
        button.dblclick();
        button.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
    }
}
