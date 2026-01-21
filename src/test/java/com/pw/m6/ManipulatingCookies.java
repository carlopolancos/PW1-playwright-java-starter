package com.pw.m6;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.Cookie;
import org.junit.jupiter.api.Test;


import java.util.List;

import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class ManipulatingCookies {

    @Test
    void cookies(Page page){
        page.navigate(HOME_WEB);
        BrowserContext ctx = page.context();
        System.out.println(ctx.cookies());

        Cookie cookie = new Cookie("cookie1", "abc").setUrl("https://playwright.dev/");
        ctx.addCookies(List.of(cookie));

        System.out.println(ctx.cookies().get(0)); // obj hash, no ToString();
        System.out.println(ctx.cookies().get(0).name);

        ctx.clearCookies();

        System.out.println(ctx.cookies());
    }
}
