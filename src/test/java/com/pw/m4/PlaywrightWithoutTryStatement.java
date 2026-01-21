package com.pw.m4;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.example.TestScriptBase;
import org.junit.jupiter.api.*;

import static org.example.Constants.HOME_WEB;

public class PlaywrightWithoutTryStatement extends TestScriptBase {



//    @Test
//    void playwrightWithtoutTry(){
//        var pw = Playwright.create();
//        Page page = pw.chromium().launch(headlessSlow()).newPage();
//        page.navigate(HOME_WEB);
//
//        pw.close();
//    }

    @Test
    void testOne(){
        page.navigate(HOME_WEB);
        System.out.println("Test 1: " + page.title());
    }

    @Test
    void testTwo(){
        page.navigate(HOME_WEB);
        System.out.println("Test 2: " + page.title());
    }
}
