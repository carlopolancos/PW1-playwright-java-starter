package com.pw.m5;

import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;

public class PerformingChecks extends TestScriptBase {

    @Test
    void performingChecks(){
        page.navigate(HOME_WEB);
        var textarea = page.locator("#textarea");

        assertThat(textarea).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(500));
        assertThat(textarea).not().isEditable();
        assertThat(textarea).isInViewport();

        assertThat(textarea).hasText("", new LocatorAssertions.HasTextOptions().setIgnoreCase(true));

        // hasValue() vs hasText()
        assertThat(textarea).hasValue("");          // for what is typed in (for text inputs)
        assertThat(textarea).hasText("");   // for what is between the tags (for divs, spans, paragraphs, ...) default .setExact(true)

        var msg = "msg";
        page.getByRole(AriaRole.CHECKBOX).check();
        textarea.fill(msg);

        assertThat(textarea).hasValue(msg);
        assertThat(textarea).hasText(msg);
    }
}
