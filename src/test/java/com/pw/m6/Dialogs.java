package com.pw.m6;

import com.microsoft.playwright.Dialog;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;

public class Dialogs extends TestScriptBase {

    String name = "Sofia";

    @Test
    void dialogDefaultHandling(){
        page.navigate(HOME_WEB);
        var nameInput = page.getByLabel("First name");
        nameInput.fill(name);

        assertThat(nameInput).hasValue(name);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Clear")).click();
        assertThat(nameInput).hasValue(name);
    }

    @Test
    void dialogAccept(){
        page.onDialog(dialog -> dialog.accept());

        page.navigate(HOME_WEB);

        var nameInput = page.getByLabel("First name");
        nameInput.fill(name);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Clear")).click();
        assertThat(nameInput).hasValue("");
    }
}
