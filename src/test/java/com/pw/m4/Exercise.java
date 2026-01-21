package com.pw.m4;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class Exercise {

    @Test
    void before(Page page){
        page.navigate(HOME_WEB);

        page.getByLabel("First name").fill("some name");
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Register")).click();
        assertThat(page.getByText("Valid first name is required")).not().isVisible();
    }
}
