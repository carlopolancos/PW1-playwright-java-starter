package com.pw.m5;

import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import static org.example.Constants.SAVINGS_WEB;

public class TextAndAttributes extends TestScriptBase {

    @Test
    void textAndAttributes(){
        page.navigate(SAVINGS_WEB);

        var form = page.locator(".needs-validation");

        System.out.println("Inner HTML");
        System.out.println(form.innerHTML()); // + HTML Tags

        System.out.println("Text Content");
        System.out.println(form.textContent()); // + whitespace & css

        System.out.println("Inner Text");
        System.out.println(form.innerText()); // trimmed
    }
}
