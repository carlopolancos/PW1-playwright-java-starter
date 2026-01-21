package com.pw.m4;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@UsePlaywright
public class AssertionsDemo {

    @Test
    void testWithPlaywrightAssertions(Page page){
        page.navigate(HOME_WEB);

        var feedback = page.locator(".invalid-feedback");
        assertEquals("Credit Association", page.title());
        assertTrue(feedback.isVisible());

        assertThat(page).hasTitle("Credit Association");
        assertThat(page).not().hasTitle("queque");
        assertThat(feedback).isVisible();
    }
}
