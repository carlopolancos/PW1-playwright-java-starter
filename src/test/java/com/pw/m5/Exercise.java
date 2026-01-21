package com.pw.m5;

import com.microsoft.playwright.options.AriaRole;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;

public class Exercise extends TestScriptBase {

    @Test
    void challenge(){
        page.navigate(HOME_WEB);
        var checkbox = page.getByRole(AriaRole.CHECKBOX);
        checkbox.check();
        var textarea = page.locator("#textarea");
        var message = "bombaabmoban";
        textarea.fill(message);
        page.getByRole(AriaRole.BUTTON, name("Save input")).click();
        page.reload();
        assertThat(checkbox).isChecked();
        assertThat(textarea).hasValue(message);

    }
}
