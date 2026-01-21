package com.pw.m3;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;

import static com.pw.m3.RecommendedLocators.headlessSlow;
import static org.example.Constants.HOME_WEB;

public class OtherLocators {

    @Test
    void outdatedLocators(){
        try (var browser = Playwright.create().chromium().launch(headlessSlow())){
            Page page = browser.newPage();
            page.navigate(HOME_WEB);

            page.check("#heard-about");
            page.fill("#textarea", "My message man");
        }
    }
}
