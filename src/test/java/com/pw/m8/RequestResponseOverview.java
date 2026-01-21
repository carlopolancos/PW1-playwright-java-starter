package com.pw.m8;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import static org.example.Constants.HOME_WEB;

@UsePlaywright
public class RequestResponseOverview {

    @Test
    void responseApiDemo(Page page){
        Response res = page.navigate(HOME_WEB);
        System.out.println(res.url());
        System.out.println(res.status());
        System.out.println(res.ok());
        System.out.println(res.headers());
        System.out.println(res.body());
        System.out.println(res.text());
    }

    @Test
    void requestApiDemo(Page page){
        Response res = page.navigate(HOME_WEB);
        Request req = res.request();
        System.out.println(req.headers());
        System.out.println(req.postData());
        System.out.println(req.method());
    }
}
