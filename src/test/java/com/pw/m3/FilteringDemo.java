package com.pw.m3;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.options.AriaRole.*;
import static com.pw.m3.RecommendedLocators.headlessSlow;
import static org.example.Constants.SAVINGS_WEB;

public class FilteringDemo {

    @Test
    void filters(){
        try(var browser = Playwright.create().chromium().launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(SAVINGS_WEB);

            var rows = page.getByRole(ROW);
            System.out.println(rows.count());

            var row = rows.filter(locatorHasText("Competition"));
            System.out.println(row.textContent());
        }
    }

    public static Locator.FilterOptions locatorHasText(String text){
        return new Locator.FilterOptions().setHasText(text);
    }
}
