package com.pw.m6;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertTrue;

@UsePlaywright
public class CodingChallenge extends TestScriptBase {

    @Test
    void codingChallenge(Page page){
        List<String> errors = new ArrayList<>();

        page.onPageError(errors::add);

        page.navigate(HOME_WEB);
        page.getByRole(AriaRole.BUTTON, name("Register")).click();

        assertTrue(errors.isEmpty(), "Expected list to be empty, but it contains: " + errors);

    }

    @Test
    void codingChallenge2(Page page){
        List<String> consoleMessages = new ArrayList<>();

        page.onConsoleMessage(msg -> {
            if ("error".equals(msg.type())){
                consoleMessages.add("Error: "+msg.text());
            }
        });

        page.navigate(HOME_WEB);
        page.getByRole(AriaRole.BUTTON, name("Register")).click();

        assertTrue(consoleMessages.isEmpty(), "Expected list to be empty, but it contains: " + consoleMessages);
    }
}
