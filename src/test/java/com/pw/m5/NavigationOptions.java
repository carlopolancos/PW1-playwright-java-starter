package com.pw.m5;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitUntilState;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;
import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class NavigationOptions {

    @Test
    void navigationOptions(Page page){
//        page.navigate(HOME_WEB, new Page.NavigateOptions().setTimeout(1));
        page.navigate(HOME_WEB);
        assertThat(page).hasTitle("CreditAssociation");

        page.reload();
        page.goBack();
        page.goForward();
    }

    @Test
    void challengeTest(Page page){
        page.navigate(HOME_WEB);
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Register")).click();
        var feedback = page.locator(".invalid-feeback").all();
        for (var item : feedback){
            assertThat(item).isVisible();
        }
        page.reload();
        for (var item : feedback){
            assertThat(item).not().isVisible();
        }
    }
}
