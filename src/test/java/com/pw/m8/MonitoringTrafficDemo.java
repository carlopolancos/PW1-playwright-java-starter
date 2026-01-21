package com.pw.m8;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.junit.UsePlaywright;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.example.Constants.HOME_WEB;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@UsePlaywright
public class MonitoringTrafficDemo {

    @Test
    void printTrafficDemo(Page page){
        page.onRequest(request -> {
            System.out.println(">> " + request.method() + " " + request.url());
        });
        page.onResponse(response -> {
            System.out.println("<< " + response.status());
        });

        page.navigate(HOME_WEB);
    }

    @Test
    void assertTrafficDemo(Page page){
        List<Integer> statusCodes = new ArrayList<>();
        page.onResponse(response -> statusCodes.add(response.status()));

        page.navigate(HOME_WEB);
        System.out.println(statusCodes);
        boolean foundMatch = statusCodes.stream()
                .anyMatch(code -> code<200 || code>299);
        assertFalse(foundMatch);
    }

    @Test
    void assertTrafficChallenge(Page page){
        List<Boolean> okResps= new ArrayList<>();
        page.onResponse(response -> okResps.add(response.ok()));

        page.navigate(HOME_WEB);
        boolean foundMatch = okResps.stream().anyMatch(response -> response == false);
        assertFalse(foundMatch);
    }

    @Test
    void assertTrafficChallenge0(Page page){
        List<Response> okResps= new ArrayList<>();
        page.onResponse(okResps::add);

        page.navigate(HOME_WEB);
        var nonOkResponses = okResps.stream()
                .filter(response -> !response.ok())
                .toList();
        assertTrue(nonOkResponses.isEmpty(), "Found responses with codes outside 200 range: \n" + pretty(nonOkResponses));
    }

    static String pretty(List<Response> list){
        return list.stream()
                .map(response -> String.format("%d: %s", response.status(), response.url()))
                .collect(Collectors.joining("\n"));
    }
}
