package com.pw.m6;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class ConsoleEvents {

    @Test
    void consoleEvents(Page page){
        // for all console events
        page.onConsoleMessage(msg -> {
            System.out.printf("Console message found %s: %s%n", msg.type(), msg.text());
        });

        page.navigate(HOME_WEB);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register")).click();
    }

    @Test
    void consoleErrors(Page page){
        // for uncaught errors
        page.onPageError(e -> {
            System.out.println("Exception: " + e);
        });

        page.navigate(HOME_WEB);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register")).click();
    }
}
