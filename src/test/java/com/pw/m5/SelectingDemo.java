package com.pw.m5;

import com.microsoft.playwright.options.SelectOption;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;
import static org.example.Constants.SAVINGS_WEB;

public class SelectingDemo extends TestScriptBase {

    @Test
    void selectingTest(){
        page.navigate(SAVINGS_WEB);
        var deposit = page.getByTestId("deposit");
        var period = page.getByTestId("period");
        var result = page.getByTestId("result");

        deposit.fill("100");
        period.selectOption("6 months");
        assertThat(result).hasText("After 6 Months you will earn $2.00 on your deposit");

        period.selectOption(new SelectOption().setLabel("1 year"));
        assertThat(result).hasText("After 1 Year you will earn $5.00 on your deposit");
    }
}
